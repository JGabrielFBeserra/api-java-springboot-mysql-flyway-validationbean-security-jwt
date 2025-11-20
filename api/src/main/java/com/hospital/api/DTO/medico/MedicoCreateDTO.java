package com.hospital.api.DTO.medico;

import com.hospital.api.DTO.EnderecoDTO;
import com.hospital.api.entities.MedicoEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record MedicoCreateDTO(
                        @NotBlank
                        @Size(min=3, max = 255)
                        String nome,

                        @NotBlank
                        @Email(message = "{email.obrigatorio}")
                        String email,

                        @NotBlank
                        String telefone,

                        @NotBlank
                        @Pattern(regexp = "\\d{4,6}")
                        String crm,
                        @NotNull
                        MedicoEnum especialidade,
                        @NotNull
                        @Valid
                        EnderecoDTO endereco)
{}
