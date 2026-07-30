package com.example.pulsecheck_backend.repository;

import com.example.pulsecheck_backend.entity.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {
    // Free CRUD methods come from JpaRepository already.
    // TODO (optional, later): add custom finders like findByIsActiveTrue()
}