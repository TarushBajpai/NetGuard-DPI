package com.tarush.dpi_backend.controller;

import com.tarush.dpi_backend.entity.NetworkFlow;
import com.tarush.dpi_backend.service.NetworkFlowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flows")
public class NetworkFlowController {

    private final NetworkFlowService networkFlowService;

    public NetworkFlowController(NetworkFlowService networkFlowService) {
        this.networkFlowService = networkFlowService;
    }

    @PostMapping
    public NetworkFlow createFlow(@RequestBody NetworkFlow flow) {
        return networkFlowService.createFlow(flow);
    }

    @GetMapping
    public List<NetworkFlow> getAllFlows() {
        return networkFlowService.getAllFlows();
    }

    @GetMapping("/session/{id}")
    public List<NetworkFlow> getFlowsBySessionId(@PathVariable Integer id) {
        return networkFlowService.getFlowsBySessionId(id);
    }
}