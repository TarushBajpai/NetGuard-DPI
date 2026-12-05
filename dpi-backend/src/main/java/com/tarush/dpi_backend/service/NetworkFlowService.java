package com.tarush.dpi_backend.service;

import com.tarush.dpi_backend.entity.NetworkFlow;
import com.tarush.dpi_backend.repository.NetworkFlowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NetworkFlowService {

    private final NetworkFlowRepository networkFlowRepository;

    public NetworkFlowService(NetworkFlowRepository networkFlowRepository) {
        this.networkFlowRepository = networkFlowRepository;
    }

    public NetworkFlow createFlow(NetworkFlow flow) {
        return networkFlowRepository.save(flow);
    }

    public List<NetworkFlow> getAllFlows() {
        return networkFlowRepository.findAll();
    }
    public List<NetworkFlow> getFlowsBySessionId(Integer id) {
        return networkFlowRepository.findByCaptureSessionId(id);
    }
}