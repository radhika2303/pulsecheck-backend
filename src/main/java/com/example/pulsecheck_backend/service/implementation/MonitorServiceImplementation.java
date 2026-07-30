package com.example.pulsecheck_backend.service.implementation;


import com.example.pulsecheck_backend.dto.MonitorRequest;
import com.example.pulsecheck_backend.dto.MonitorResponse;
import com.example.pulsecheck_backend.entity.Monitor;
import com.example.pulsecheck_backend.repository.MonitorRepository;
import com.example.pulsecheck_backend.service.MonitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MonitorServiceImplementation implements MonitorService {

    private final MonitorRepository monitorRepository;

    public MonitorResponse createMonitor(MonitorRequest request) {
        Monitor monitor = Monitor.builder()
                .name(request.getName())
                .url(request.getUrl())
                .checkIntervalSeconds(request.getCheckIntervalSeconds())
                .expectedStatusCode(request.getExpectedStatusCode())
                .isActive(true)
                .build();
        Monitor savedMonitor = monitorRepository.save(monitor);

        return mapToResponse(savedMonitor);
    }

    public List<MonitorResponse> getAllMonitors() {
        List<MonitorResponse> responses =  monitorRepository.findAll().stream().map(this::mapToResponse).toList();
        return responses;
    }

    public MonitorResponse getMonitorById(Long id) {
        Monitor savedMonitor = monitorRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Monitor not found with id: " + id));
        return mapToResponse(savedMonitor);
    }

    public MonitorResponse updateMonitor(Long id, MonitorRequest request) {
        Monitor existing = monitorRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Monitor not found with id: " + id));
        existing.setName(request.getName());
        existing.setUrl(request.getUrl());
        existing.setCheckIntervalSeconds(request.getCheckIntervalSeconds());
        existing.setExpectedStatusCode(request.getExpectedStatusCode());
        Monitor updated = monitorRepository.save(existing);
        return mapToResponse(updated);
    }

    public void deleteMonitor(Long id) {
        Optional<Monitor> savedMonitor = monitorRepository.findById(id);
        if(savedMonitor.isPresent()) {
            monitorRepository.deleteById(id);
        }
    }

    private MonitorResponse mapToResponse(com.example.pulsecheck_backend.entity.Monitor monitor) {
        return MonitorResponse.builder()
                .id(monitor.getId())
                .name(monitor.getName())
                .url(monitor.getUrl())
                .checkIntervalSeconds(monitor.getCheckIntervalSeconds())
                .expectedStatusCode(monitor.getExpectedStatusCode())
                .isActive(monitor.getIsActive())
                .createdAt(monitor.getCreatedAt())
                .build();
    }
}