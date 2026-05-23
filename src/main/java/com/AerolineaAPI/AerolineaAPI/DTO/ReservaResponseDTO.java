package com.AerolineaAPI.AerolineaAPI.DTO;

import com.AerolineaAPI.AerolineaAPI.model.ClaseAsiento;
import com.AerolineaAPI.AerolineaAPI.model.Reserva;

import java.time.LocalDateTime;

public class ReservaResponseDTO {

    private Long id;
    private Long vueloId;
    private Long pasajeroId;
    private ClaseAsiento clase;
    private LocalDateTime fechaReserva;
    private String pasajeroNombre;
    private String vueloOrigen;
    private String vueloDestino;

    public ReservaResponseDTO() {
    }

    public static ReservaResponseDTO desde(Reserva reserva) {
        ReservaResponseDTO dto = new ReservaResponseDTO();
        dto.id = reserva.getId();
        dto.pasajeroNombre = reserva.getPasajero().getNombre() + " " + reserva.getPasajero().getApellido();
        dto.vueloId = reserva.getVuelo().getId();
        dto.pasajeroId = reserva.getPasajero().getId();
        dto.clase = reserva.getClase();
        dto.fechaReserva = reserva.getFechaReserva();
        dto.vueloOrigen = reserva.getVuelo().getOrigen();
        dto.vueloDestino = reserva.getVuelo().getDestino();
        return dto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPasajeroNombre() {
        return pasajeroNombre;
    }

    public void setPasajeroNombre(String pasajeroNombre) {
        this.pasajeroNombre = pasajeroNombre;
    }

    public String getVueloOrigen() {
        return vueloOrigen;
    }

    public void setVueloOrigen(String vueloOrigen) {
        this.vueloOrigen = vueloOrigen;
    }

    public String getVueloDestino() {
        return vueloDestino;
    }

    public void setVueloDestino(String vueloDestino) {
        this.vueloDestino = vueloDestino;
    }

    public Long getVueloId() {
        return vueloId;
    }

    public void setVueloId(Long vueloId) {
        this.vueloId = vueloId;
    }

    public Long getPasajeroId() {
        return pasajeroId;
    }

    public void setPasajeroId(Long pasajeroId) {
        this.pasajeroId = pasajeroId;
    }

    public ClaseAsiento getClase() {
        return clase;
    }

    public void setClase(ClaseAsiento clase) {
        this.clase = clase;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
}
