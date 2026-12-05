
package com.tarush.dpi_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alert")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private CaptureSession captureSession;

    @ManyToOne
    @JoinColumn(name = "flow_id", nullable = false)
    private NetworkFlow networkFlow;

    @ManyToOne
    @JoinColumn(name = "rule_id", nullable = false)
    private SecurityRule securityRule;

    private String message;

    private String severity;

    private LocalDateTime timestamp;
}
