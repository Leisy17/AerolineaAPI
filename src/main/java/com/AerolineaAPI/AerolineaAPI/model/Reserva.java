package com.AerolineaAPI.AerolineaAPI.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime fechaReserva;

    @Enumerated(EnumType.STRING)
    private ClaseAsiento clase;

    @ManyToOne
    @JoinColumn(name = "pasajero_id", nullable = false)
    private Pasajero pasajeroId;

    @ManyToOne
    @JoinColumn(name="vuelo_id", nullable = false)
    private Vuelo vueloId;

    public Reserva() {
    }

    public Reserva(LocalDateTime fechaReserva, ClaseAsiento clase, Pasajero pasajero, Vuelo vuelo) {
        this.fechaReserva = fechaReserva;
        this.clase = clase;
        this.pasajeroId = pasajero;
        this.vueloId = vuelo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public ClaseAsiento getClase() {
        return clase;
    }

    public void setClase(ClaseAsiento clase) {
        this.clase = clase;
    }

    public Pasajero getPasajero() {
        return pasajeroId;
    }

    public void setPasajero(Pasajero pasajero) {
        this.pasajeroId = pasajero;
    }

    public Vuelo getVuelo() {
        return vueloId;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vueloId = vuelo;
    }
}
