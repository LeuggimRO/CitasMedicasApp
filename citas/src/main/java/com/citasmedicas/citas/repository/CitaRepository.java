package com.citasmedicas.citas.repository;

import com.citasmedicas.citas.model.Citas;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Citas, Long> {
}
