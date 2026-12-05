
package com.tarush.dpi_backend.service;

import com.tarush.dpi_backend.entity.CaptureSession;
import com.tarush.dpi_backend.repository.CaptureSessionRepository;
import com.tarush.dpi_backend.repository.NetworkFlowRepository;
import com.tarush.dpi_backend.repository.AlertRepository;
import com.tarush.dpi_backend.repository.SecurityRuleRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.tarush.flow.Flow;
import com.tarush.flow.FlowKey;
import com.tarush.dpi_backend.entity.NetworkFlow;

import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class AnalysisService {

    private final DPIEngineService dpiEngineService;
    private final CaptureSessionRepository captureSessionRepository;
    private final NetworkFlowRepository networkFlowRepository;
    private final AlertRepository alertRepository;
    private final SecurityRuleRepository securityRuleRepository;

    public DPIEngineService.DPIEngineResult analyzeSession(Integer sessionId)
            throws IOException {

        CaptureSession session = captureSessionRepository.findById(sessionId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Capture session not found"));

        if ("ANALYZED".equals(session.getStatus())) {
            throw new IllegalStateException(
                    "This capture session has already been analyzed"
            );
        }

        Path filePath = Paths.get("uploads")
                .toAbsolutePath()
                .normalize()
                .resolve(session.getFileName())
                .normalize();

        if (!Files.isRegularFile(filePath)) {
            throw new IOException("PCAP file not found: " + filePath);
        }


        DPIEngineService.DPIEngineResult result =
                dpiEngineService.analyze(filePath.toString());

        for (DPIEngineService.FlowAnalysis flowAnalysis :
                result.flowAnalyses()) {

            Flow flow = flowAnalysis.flow();
            FlowKey key = flow.getKey();

            NetworkFlow networkFlow = new NetworkFlow();

            networkFlow.setCaptureSession(session);
            networkFlow.setSourceIp(key.getIp1());
            networkFlow.setDestinationIp(key.getIp2());
            networkFlow.setSourcePort(key.getPort1());
            networkFlow.setDestinationPort(key.getPort2());
            networkFlow.setProtocol(key.getProtocol());
            networkFlow.setPacketCount((long) flow.getPacketCount());
            networkFlow.setTotalBytes(flow.getTotalBytes());
            networkFlow.setDuration(flow.getDurationMicros());

            NetworkFlow savedNetworkFlow =
                    networkFlowRepository.save(networkFlow);

            for (com.tarush.security.Alert engineAlert : flowAnalysis.alerts()) {

                var securityRule = securityRuleRepository
                        .findByRuleName(engineAlert.getType())
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Security rule not found: " + engineAlert.getType()
                                ));

                com.tarush.dpi_backend.entity.Alert dbAlert =
                        new com.tarush.dpi_backend.entity.Alert();

                dbAlert.setCaptureSession(session);
                dbAlert.setNetworkFlow(savedNetworkFlow);
                dbAlert.setSecurityRule(securityRule);

                dbAlert.setMessage(engineAlert.getMessage());
                dbAlert.setSeverity(engineAlert.getSeverity());
                dbAlert.setTimestamp(java.time.LocalDateTime.now());

                alertRepository.save(dbAlert);
            }
        }

        session.setTotalPackets((long) result.totalPackets());
        session.setStatus("ANALYZED");

        captureSessionRepository.save(session);

        return result;

    }
}