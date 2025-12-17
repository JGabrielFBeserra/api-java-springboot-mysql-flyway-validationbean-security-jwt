package com.hospital.api.DTO.medico;

import com.hospital.api.entities.Medico;
import com.hospital.api.entities.MedicoEnum;

public record MedicoListDTO(
        Long id,
        String name,
                            String email,
                            String crm,
                            MedicoEnum especialidade) {

    public MedicoListDTO(Medico medico) {
        this(medico.getId(), medico.getNome(), medico.getEmail(), medico.getCrm(), medico.getEspecialidade());
    }
}
