
package com.tarush.dpi_backend.service;

import com.tarush.dpi_backend.entity.Alert;
import com.tarush.dpi_backend.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public Alert createAlert(Alert alert) {
        return alertRepository.save(alert);
    }

    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }
    public List<Alert> getAlertsBySessionId(Integer id) {
        return alertRepository.findByCaptureSessionId(id);
    }
}
