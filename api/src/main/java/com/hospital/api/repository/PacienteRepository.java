package com.hospital.api.repository;

import com.hospital.api.entities.Paciente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.web.PageableDefault;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Page<Paciente> findAllByStatusTrue(@PageableDefault(size = 10, sort={"nome"}) Pageable pageable);

}
