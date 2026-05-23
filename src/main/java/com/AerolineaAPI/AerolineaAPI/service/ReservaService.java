package com.AerolineaAPI.AerolineaAPI.service;

import com.AerolineaAPI.AerolineaAPI.DTO.ReservaRequestDTO;
import com.AerolineaAPI.AerolineaAPI.DTO.ReservaResponseDTO;
import com.AerolineaAPI.AerolineaAPI.model.Pasajero;
import com.AerolineaAPI.AerolineaAPI.model.Reserva;
import com.AerolineaAPI.AerolineaAPI.model.Vuelo;
import com.AerolineaAPI.AerolineaAPI.repository.PasajeroRepository;
import com.AerolineaAPI.AerolineaAPI.repository.ReservaRepository;
import com.AerolineaAPI.AerolineaAPI.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;
    private final ReservaRepository reservaRepository;

    @Autowired
    public ReservaService(PasajeroRepository pasajeroRepository, VueloRepository vueloRepository, ReservaRepository reservaRepository) {
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
        this.reservaRepository = reservaRepository;
    }

    public ReservaResponseDTO findById(Long id) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null) return null;
        return ReservaResponseDTO.desde(reserva);
    }

    public List<ReservaResponseDTO> findAll() {
        return reservaRepository.findAll().stream().map(ReservaResponseDTO::desde).collect(Collectors.toList());
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);
        Reserva reserva = new Reserva(dto.getFechaReserva(), dto.getClase(), pasajero, vuelo);
        return ReservaResponseDTO.desde(reservaRepository.save(reserva));
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva existente = reservaRepository.findById(id).orElse(null);
        if (existente == null) return null;
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);
        existente.setPasajero(pasajero);
        existente.setVuelo(vuelo);
        existente.setClase(dto.getClase());
        existente.setFechaReserva(dto.getFechaReserva());
        return ReservaResponseDTO.desde(reservaRepository.save(existente));
    }

    public void delete(Long id) { reservaRepository.deleteById(id);}
}
