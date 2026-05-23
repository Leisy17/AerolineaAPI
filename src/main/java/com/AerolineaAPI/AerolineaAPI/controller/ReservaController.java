package com.AerolineaAPI.AerolineaAPI.controller;

import com.AerolineaAPI.AerolineaAPI.DTO.ReservaRequestDTO;
import com.AerolineaAPI.AerolineaAPI.DTO.ReservaResponseDTO;
import com.AerolineaAPI.AerolineaAPI.model.Reserva;
import com.AerolineaAPI.AerolineaAPI.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {
    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> findAll() { return ResponseEntity.ok(reservaService.findAll());}

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> findById(@PathVariable Long id) {
        ReservaResponseDTO reserva = reservaService.findById(id);
        if (reserva == null) { return ResponseEntity.notFound().build();}
        return ResponseEntity.ok(reserva);
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> save(@Valid @RequestBody ReservaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ReservaRequestDTO dto) {
        ReservaResponseDTO actualizado = reservaService.update(id, dto);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ReservaResponseDTO reserva = reservaService.findById(id);
        if (reserva == null) { return ResponseEntity.notFound().build();}
        reservaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
