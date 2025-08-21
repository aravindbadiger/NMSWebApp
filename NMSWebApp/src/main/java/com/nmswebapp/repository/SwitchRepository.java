package com.nmswebapp.repository;

import com.nmswebapp.model.Switch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SwitchRepository extends JpaRepository<Switch, Long> {
    Switch findByIpAddress(String ipAddress);
}
