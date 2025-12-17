package com.hospital.api.DTO.medico;

import com.hospital.api.entities.Endereco;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MedicoPutDTO (
                            @NotNull
                            Long id,
                            @NotBlank(message = "{email.obrigatorio}")
                            String name,
                            @NotBlank
                            String telefone,
                            Endereco endereco){
}
