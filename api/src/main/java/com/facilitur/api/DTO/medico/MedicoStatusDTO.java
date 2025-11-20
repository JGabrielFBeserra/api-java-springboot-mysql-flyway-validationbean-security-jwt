package com.hospital.api.DTO.medico;

import com.hospital.api.entities.Medico;

public record MedicoStatusDTO (Long id, String nome, boolean status){
    public MedicoStatusDTO(Medico medico) {
        this(medico.getId(), medico.getNome(), medico.isStatus());
    }
}
