package com.tarush.dpi_backend.controller;

import com.tarush.dpi_backend.entity.CaptureSession;
import com.tarush.dpi_backend.service.CaptureSessionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

import com.tarush.dpi_backend.service.AnalysisService;


@RestController
@RequestMapping("/api/sessions")
public class CaptureSessionController {

    private final CaptureSessionService captureSessionService;
    private final AnalysisService analysisService;

    public CaptureSessionController(
            CaptureSessionService captureSessionService,
            AnalysisService analysisService) {

        this.captureSessionService = captureSessionService;
        this.analysisService = analysisService;
    }

    // Get all capture sessions
    @GetMapping
    public List<CaptureSession> getAllSessions() {
        return captureSessionService.getAllSessions();
    }
    @PostMapping
    public CaptureSession createSession(@RequestBody CaptureSession session) {
        return captureSessionService.createSession(session);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Object> getSession(@PathVariable Integer id){
        Optional<CaptureSession> session = captureSessionService.getSessionById(id);
        if(session.isPresent()){
            return ResponseEntity.ok(session.get());
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSession(@PathVariable Integer id) {
        boolean deleted = captureSessionService.deleteSession(id);
        if (deleted) {
            return ResponseEntity.ok("Session deleted successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Session not found");
    }

    @PostMapping("/upload")
    public CaptureSession uploadPcap(@RequestParam("file") MultipartFile file)
            throws IOException {
        return captureSessionService.uploadPcap(file);
    }

    @PostMapping("/{id}/analyze")
    public ResponseEntity<Object> analyzeSession(@PathVariable Integer id)
            throws IOException {

        try {
            return ResponseEntity.ok(
                    analysisService.analyzeSession(id)
            );
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(e.getMessage());
        }
    }

}