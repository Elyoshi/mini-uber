package com.miniuber.driver.repository;

import com.miniuber.driver.model.Driver;
import com.miniuber.driver.model.DriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findByEstado(DriverStatus estado);
}
