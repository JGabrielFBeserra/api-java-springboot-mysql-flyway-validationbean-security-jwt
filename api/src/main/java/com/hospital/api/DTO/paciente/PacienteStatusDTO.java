package com.hospital.api.DTO.paciente;

import com.hospital.api.entities.Paciente;

public record PacienteStatusDTO(Long id, String nome, boolean status) {
    public PacienteStatusDTO(Paciente paciente) {
        this(paciente.getId(), paciente.getNome(), paciente.isStatus());
    }
}
