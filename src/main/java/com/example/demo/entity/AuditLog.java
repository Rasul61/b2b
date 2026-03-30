package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // kto sdelal
    private String performedby;

    // cto sdelano
    private String action;

    private String entityName;

    private Long entityId;

    @Column(length = 1000)
    private String details;

    private LocalDateTime createdAt = LocalDateTime.now();

}