package com.hospital.api.DTO.paciente;

import com.hospital.api.entities.Endereco;
import jakarta.validation.constraints.NotNull;

public record PacientePutDTO(@NotNull
                             Long id,
                             String name,
                             String telefone,
                             Endereco endereco) {}
