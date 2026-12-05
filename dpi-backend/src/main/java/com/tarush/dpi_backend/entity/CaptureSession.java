package com.tarush.dpi_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "capture_session")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CaptureSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String fileName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long totalPackets;
    private String status;

}