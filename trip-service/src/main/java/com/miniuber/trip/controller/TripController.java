package com.miniuber.trip.controller;


import com.miniuber.trip.client.DriverClient;
import com.miniuber.trip.client.DriverDto;
import com.miniuber.trip.dto.CrearViajeRequest;
import com.miniuber.trip.model.Trip;
import com.miniuber.trip.model.TripStatus;
import com.miniuber.trip.repository.TripRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/trips")
public class TripController {

    private final TripRepository repository;
    private final DriverClient driverClient;

    public TripController(TripRepository repository, DriverClient driverClient) {
        this.repository = repository;
        this.driverClient = driverClient;
    }

    @PostMapping
    public Trip solicitar(@RequestBody CrearViajeRequest request) {
        List<DriverDto> disponibles = driverClient.obtenerDisponibles();
        if (disponibles.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay conductores disponibles");
        }
        DriverDto conductor = disponibles.get(0);

        driverClient.cambiarEstado(conductor.id(), "OCUPADO");

        Trip trip = new Trip();
        trip.setPasajeroId(request.pasajeroId());
        trip.setOrigen(request.origen());
        trip.setDestino(request.destino());
        trip.setConductorId(conductor.id());
        trip.setEstado(TripStatus.ASIGNADO);
        return repository.save(trip);
    }

    @PutMapping("/{id}/finish")
    public Trip finalizar(@PathVariable Long id){
        Trip trip = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Viaje no encontrado"));
        trip.setEstado(TripStatus.FINALIZADO);
        driverClient.cambiarEstado(trip.getConductorId(),"DISPONIBLE");
        return repository.save(trip);
    }
}

