package com.miniuber.trip.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class DriverClient {
    private final RestClient restClient;

    public DriverClient() {
        this.restClient= RestClient.create("http://localhost:8081");
    }
    public List<DriverDto>obtenerDisponibles(){
        DriverDto[] respuesta = restClient.get()
                .uri("/drivers/available")
                .retrieve()
                .body(DriverDto[].class);
        return List.of(respuesta);
    }
    public void cambiarEstado(Long id, String estado) {
        restClient.put()
                .uri("/drivers/{id}/status?estado={estado}", id, estado)
                .retrieve()
                .toBodilessEntity();
    }

}
