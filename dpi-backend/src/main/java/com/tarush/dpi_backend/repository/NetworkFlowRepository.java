package com.tarush.dpi_backend.repository;

import com.tarush.dpi_backend.entity.NetworkFlow;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NetworkFlowRepository extends JpaRepository<NetworkFlow, Integer> {
    List<NetworkFlow> findByCaptureSessionId(Integer id);
}