package com.tarush.dpi_backend.repository;

import com.tarush.dpi_backend.entity.CaptureSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaptureSessionRepository extends JpaRepository<CaptureSession, Integer> {

}