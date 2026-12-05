
package com.tarush.dpi_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "security_rule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SecurityRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "rule_name", nullable = false, unique = true)
    private String ruleName;

    private String description;

    private Long threshold;

    private String severity;

    private Boolean enabled = true;
}
