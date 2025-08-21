package com.nmswebapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Telemetry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long deviceId;
    private String metric;
    private String value;
    private LocalDateTime timestamp;
    // getters and setters
}
