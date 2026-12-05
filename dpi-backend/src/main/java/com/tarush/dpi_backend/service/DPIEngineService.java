
package com.tarush.dpi_backend.service;

import com.tarush.factory.PacketFactory;
import com.tarush.pcap.CapturedPacket;
import com.tarush.model.Packet;
import com.tarush.parser.PacketParser;
import com.tarush.flow.Flow;
import com.tarush.flow.FlowTracker;
import com.tarush.security.Alert;
import com.tarush.security.AlertEngine;
import com.tarush.security.HighPacketRateRule;
import com.tarush.security.HighTrafficRule;
import com.tarush.security.SuspiciousPortRule;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class DPIEngineService {

    public record FlowAnalysis(Flow flow, List<Alert> alerts) {}

    public record DPIEngineResult(
            int totalPackets,
            List<FlowAnalysis> flowAnalyses
    ) {}

    public DPIEngineResult analyze(String filePath) throws IOException {


        List<CapturedPacket> packets =
                PacketFactory.createPacket(filePath);


        FlowTracker flowTracker = new FlowTracker();
        int parsedPacketCount = 0;

        for (CapturedPacket capturedPacket : packets) {

            Packet packet = PacketParser.parse(
                    capturedPacket.getData(),
                    capturedPacket.getTimestampSeconds(),
                    capturedPacket.getTimestampMicroseconds()
            );

            if (packet != null) {
                flowTracker.addPacket(packet);
                parsedPacketCount++;
            }
        }


        AlertEngine alertEngine = new AlertEngine();

        alertEngine.addRule(new HighPacketRateRule(10));
        alertEngine.addRule(new HighTrafficRule(50));
        alertEngine.addRule(
                new SuspiciousPortRule(Set.of(23, 4444, 3389))
        );

        List<FlowAnalysis> results = new ArrayList<>();

        for (Flow flow : flowTracker.getFlows().values()) {

            List<Alert> alerts = alertEngine.analyze(flow);

            results.add(new FlowAnalysis(flow, alerts));
        }

        return new DPIEngineResult(parsedPacketCount, results);
    }
}
