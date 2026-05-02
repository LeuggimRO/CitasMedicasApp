package com.citasmedicas.citas.repository;

import com.citasmedicas.citas.model.Horario;
import com.citasmedicas.citas.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioRepository extends JpaRepository<Horario, Long> {
}
