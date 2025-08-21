package com.nmswebapp.controller;

import com.nmswebapp.model.Telemetry;
import com.nmswebapp.repository.TelemetryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {
    @Autowired
    private TelemetryRepository telemetryRepository;

    @GetMapping
    public List<Telemetry> getAllTelemetry() {
        return telemetryRepository.findAll();
    }

    @PostMapping
    public Telemetry addTelemetry(@RequestBody Telemetry telemetry) {
        return telemetryRepository.save(telemetry);
    }
}
