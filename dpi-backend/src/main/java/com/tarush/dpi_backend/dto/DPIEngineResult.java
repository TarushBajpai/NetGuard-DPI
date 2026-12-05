
package com.tarush.dpi_backend.dto;

import com.tarush.flow.Flow;
import com.tarush.security.Alert;

import java.util.List;

public record DPIEngineResult(
        int totalPackets,
        List<FlowAnalysis> flowAnalyses
) {
    public record FlowAnalysis(
            Flow flow,
            List<Alert> alerts
    ) {}
}
