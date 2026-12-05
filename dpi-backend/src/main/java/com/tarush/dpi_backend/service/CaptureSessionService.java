package com.tarush.dpi_backend.service;

import com.tarush.dpi_backend.entity.CaptureSession;
import com.tarush.dpi_backend.repository.CaptureSessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class CaptureSessionService {

    private final CaptureSessionRepository captureSessionRepository;

    public CaptureSessionService(CaptureSessionRepository captureSessionRepository) {
        this.captureSessionRepository = captureSessionRepository;
    }

    public CaptureSession createSession(CaptureSession session) {
        return captureSessionRepository.save(session);
    }

    public List<CaptureSession> getAllSessions() {
        return captureSessionRepository.findAll();
    }

    public Optional<CaptureSession> getSessionById(Integer id) {
        return captureSessionRepository.findById(id);
    }

    public boolean deleteSession(Integer id) {
        if (captureSessionRepository.existsById(id)) {
            captureSessionRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public CaptureSession uploadPcap(MultipartFile file) throws IOException {

        String originalName = file.getOriginalFilename();

        if (file.isEmpty()) {
            throw new IllegalArgumentException("Empty PCAP file");
        }

        String fileName = originalName == null
                ? "capture.pcap"
                : Paths.get(originalName).getFileName().toString();

        Path uploadDir = Paths.get("uploads");
        Files.createDirectories(uploadDir);

        String storedName = UUID.randomUUID() + "_" + fileName;

        Files.copy(
                file.getInputStream(),
                uploadDir.resolve(storedName),
                StandardCopyOption.REPLACE_EXISTING
        );

        CaptureSession session = new CaptureSession();
        session.setFileName(storedName);
        session.setStatus("UPLOADED");
        session.setTotalPackets(0L);

        return captureSessionRepository.save(session);
    }
}