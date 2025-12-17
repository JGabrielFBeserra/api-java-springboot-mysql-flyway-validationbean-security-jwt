package com.hospital.api.DTO.medico;

import com.hospital.api.entities.Endereco;
import com.hospital.api.entities.Medico;
import com.hospital.api.entities.MedicoEnum;

public record MedicoAllDataDTO(Long id, String nome, String email, String telefone, String crm, MedicoEnum especialidade, Endereco endereco) {


    public MedicoAllDataDTO(Medico medico) {
        this(medico.getId(), medico.getNome(),medico.getEmail(),medico.getTelefone(), medico.getCrm(), medico.getEspecialidade(), medico.getEndereco());
    }
}
