package com.AerolineaAPI.AerolineaAPI.service;

import com.AerolineaAPI.AerolineaAPI.model.Vuelo;
import com.AerolineaAPI.AerolineaAPI.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VueloService {
    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public Vuelo findById(Long id) { return vueloRepository.findById(id).orElse(null); }

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo update(Long id, Vuelo vuelo) {
        Vuelo vueloExistente = vueloRepository.findById(id).orElse(null);
        if (vueloExistente == null) {
            return null;
        }
        vueloExistente.setDestino(vuelo.getDestino());
        vueloExistente.setEstado(vuelo.getEstado());
        vueloExistente.setFechaHora(vuelo.getFechaHora());
        vueloExistente.setOrigen(vuelo.getOrigen());
        return vueloRepository.save(vueloExistente);
    }

        public void delete(Long id) { vueloRepository.deleteById(id);}
}
