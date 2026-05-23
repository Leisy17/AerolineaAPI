package com.AerolineaAPI.AerolineaAPI.controller;

import com.AerolineaAPI.AerolineaAPI.DTO.ReservaResponseDTO;
import com.AerolineaAPI.AerolineaAPI.model.Vuelo;
import com.AerolineaAPI.AerolineaAPI.service.VueloService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vuelos")
public class VueloController {
    private final VueloService vueloService;

    @Autowired
    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public ResponseEntity<List<Vuelo>> getVuelos() {
        return ResponseEntity.ok(vueloService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vuelo> getVuelo(@PathVariable Long id) {
        Vuelo vueloExistente = vueloService.findById(id);
        if (vueloExistente == null) { ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
        return ResponseEntity.ok(vueloExistente);
    }

    @PostMapping
    public ResponseEntity<Vuelo> saveVuelo(@Valid @RequestBody Vuelo vuelo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vueloService.save(vuelo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vuelo> updateVuelo(@PathVariable Long id, @Valid @RequestBody Vuelo vuelo) {
        Vuelo vueloActualizado = vueloService.update(id, vuelo);
        if (vueloActualizado == null) { return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
        return ResponseEntity.ok(vueloActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVuelo(@PathVariable Long id) {
        Vuelo vuelo = vueloService.findById(id);
        if (vuelo == null) { return ResponseEntity.notFound().build();}
        vueloService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
