package com.AerolineaAPI.AerolineaAPI.controller;

import com.AerolineaAPI.AerolineaAPI.model.Pasajero;
import com.AerolineaAPI.AerolineaAPI.service.PasajeroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pasajeros")
public class PasajeroController {
    private final PasajeroService pasajeroService;

    @Autowired
    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public ResponseEntity<List<Pasajero>> getPasajeros() {
        return ResponseEntity.ok(pasajeroService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pasajero> getPasajero(@PathVariable Long id) {
        Pasajero pasajeroExistente = pasajeroService.findById(id);
        if (pasajeroExistente == null) { return ResponseEntity.noContent().build();}
        return ResponseEntity.ok(pasajeroExistente);
    }

    @PostMapping
    public ResponseEntity<Pasajero> savePasajero(@Valid @RequestBody Pasajero pasajero) {
        System.out.println(pasajero.getApellido());
        return ResponseEntity.status(HttpStatus.CREATED).body(pasajeroService.save(pasajero));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pasajero> updatePasajero(@PathVariable Long id, @Valid @RequestBody Pasajero pasajero) {
        Pasajero pasajeroActualizado = pasajeroService.update(id, pasajero);
        if (pasajeroActualizado == null ) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pasajeroActualizado);
    }
}
