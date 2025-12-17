package com.hospital.api.repository;

import com.hospital.api.entities.Medico;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Page<Medico> findAllByStatusTrue(@PageableDefault(size = 10, sort={"nome"}) Pageable pageable);

}
