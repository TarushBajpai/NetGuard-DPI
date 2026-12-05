package com.tarush.dpi_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "network_flow")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NetworkFlow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private CaptureSession captureSession;

    private String sourceIp;
    private String destinationIp;
    private Integer sourcePort;
    private Integer destinationPort;
    private String protocol;
    private Long packetCount;
    private Long totalBytes;
    private Long duration;
}