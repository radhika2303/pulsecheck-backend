package com.example.pulsecheck_backend.controller;

import com.example.pulsecheck_backend.dto.MonitorRequest;
import com.example.pulsecheck_backend.dto.MonitorResponse;
import com.example.pulsecheck_backend.service.MonitorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/monitors")
@RequiredArgsConstructor
public class MonitorController {

    private final MonitorService monitorService;

    @PostMapping
    public ResponseEntity<MonitorResponse> create(@Valid @RequestBody MonitorRequest request) {
        MonitorResponse response = monitorService.createMonitor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MonitorResponse>> getAll() {
        return ResponseEntity.ok(monitorService.getAllMonitors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MonitorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(monitorService.getMonitorById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MonitorResponse> update(@PathVariable Long id, @Valid @RequestBody MonitorRequest request) {
        return ResponseEntity.ok(monitorService.updateMonitor(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        monitorService.deleteMonitor(id);
        return ResponseEntity.noContent().build();
    }
}

/*

    POST   /api/v1/monitors
    GET    /api/v1/monitors
    GET    /api/v1/monitors/{id}
    PUT    /api/v1/monitors/{id}
    DELETE /api/v1/monitors/{id}

*/