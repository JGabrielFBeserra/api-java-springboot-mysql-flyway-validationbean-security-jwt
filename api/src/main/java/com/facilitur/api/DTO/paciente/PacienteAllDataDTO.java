package com.hospital.api.DTO.paciente;


import com.hospital.api.entities.Endereco;
import com.hospital.api.entities.Paciente;


public record PacienteAllDataDTO(Long id, String nome, String email, String cpf, Endereco endereco, String telefone, boolean status) {
    public PacienteAllDataDTO (Paciente paciente){
        this(paciente.getId(), paciente.getNome(), paciente.getEmail(), paciente.getCpf(), paciente.getEndereco(), paciente.getTelefone(), paciente.isStatus());
    }
}
