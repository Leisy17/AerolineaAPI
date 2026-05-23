package com.AerolineaAPI.AerolineaAPI.service;

import com.AerolineaAPI.AerolineaAPI.model.Pasajero;
import com.AerolineaAPI.AerolineaAPI.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {
    private final PasajeroRepository pasajeroRepository;

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }
    public Pasajero findById(Long id) {
        return pasajeroRepository.findById(id).orElse(null);
    }
    public List<Pasajero> findAll() {
        return pasajeroRepository.findAll();
    }

    public Pasajero save(Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }
    public Pasajero update(Long id, Pasajero pasajero) {
        Pasajero pasajeroExistente = pasajeroRepository.findById(id).orElse(null);
        if (pasajeroExistente == null) {
            return null;
        }

        pasajeroExistente.setApellido(pasajero.getApellido());
        pasajeroExistente.setDocumento(pasajero.getDocumento());
        pasajeroExistente.setEmail(pasajero.getEmail());
        pasajeroExistente.setNombre(pasajero.getNombre());
        return pasajeroRepository.save(pasajeroExistente);
    }

    public void delete(Long id) { pasajeroRepository.deleteById(id);}

}
