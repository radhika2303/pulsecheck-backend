package com.example.pulsecheck_backend.service;

import com.example.pulsecheck_backend.dto.MonitorRequest;
import com.example.pulsecheck_backend.dto.MonitorResponse;
import com.example.pulsecheck_backend.entity.Monitor;
import com.example.pulsecheck_backend.repository.MonitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface MonitorService {

    MonitorResponse createMonitor(MonitorRequest request);

    List<MonitorResponse> getAllMonitors();

    MonitorResponse getMonitorById(Long id);

    MonitorResponse updateMonitor(Long id, MonitorRequest request);

    void deleteMonitor(Long id);
}