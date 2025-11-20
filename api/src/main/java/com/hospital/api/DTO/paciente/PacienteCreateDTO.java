package com.hospital.api.DTO.paciente;

import com.hospital.api.DTO.EnderecoDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record PacienteCreateDTO(
                            @NotBlank
                            String nome,
                            @NotBlank
                            @Email
                            String email,
                            @NotBlank
                            String telefone,
                            @NotBlank
                            @Pattern(regexp = "\\d{3}\\.?\\d{3}\\.?\\d{3}\\-?\\d{2}")
                            String cpf,
                            @NotNull
                            @Valid
                            EnderecoDTO endereco )
{}

