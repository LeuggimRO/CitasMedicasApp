package com.citasmedicas.citas.repository;

import com.citasmedicas.citas.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
}
