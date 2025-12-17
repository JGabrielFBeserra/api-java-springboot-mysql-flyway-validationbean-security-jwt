package com.hospital.api.DTO.paciente;

import com.hospital.api.entities.Paciente;

public record PacienteListDTO(
                                Long id,
                                String nome,
                                String email,
                                String telefone,
                                String cpf) {
    public PacienteListDTO(Paciente paciente){
        this(paciente.getId(), paciente.getNome(), paciente.getEmail(), paciente.getTelefone(), paciente.getCpf());
    }
}
