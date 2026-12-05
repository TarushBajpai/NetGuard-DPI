
package com.tarush.dpi_backend.controller;

import com.tarush.dpi_backend.entity.Alert;
import com.tarush.dpi_backend.service.AlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping
    public Alert createAlert(@RequestBody Alert alert) {
        return alertService.createAlert(alert);
    }

    @GetMapping
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    @GetMapping("/session/{id}")
    public List<Alert> getAlertsBySessionId(@PathVariable Integer id) {
        return alertService.getAlertsBySessionId(id);
    }
}
