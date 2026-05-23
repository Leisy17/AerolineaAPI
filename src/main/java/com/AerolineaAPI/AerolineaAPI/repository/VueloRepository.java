package com.AerolineaAPI.AerolineaAPI.repository;

import com.AerolineaAPI.AerolineaAPI.model.Vuelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VueloRepository extends JpaRepository<Vuelo, Long> {
}
