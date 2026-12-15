package com.miniuber.driver.controller;

import com.miniuber.driver.model.Driver;
import com.miniuber.driver.model.DriverStatus;
import com.miniuber.driver.repository.DriverRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {
    private final DriverRepository repository;

    public DriverController(DriverRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Driver> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Driver crear(@RequestBody Driver driver){
        return repository.save(driver);
    }
    @GetMapping("/available")
    public List<Driver> disponibles() {
        return repository.findByEstado(DriverStatus.DISPONIBLE);
    }

    @PutMapping("/{id}/status")
    public Driver cambiarEstado(@PathVariable Long id,@RequestParam DriverStatus estado){
        Driver driver = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Conductor no encontrado"));
        driver.setEstado(estado);
        return repository.save(driver);
    }

}
