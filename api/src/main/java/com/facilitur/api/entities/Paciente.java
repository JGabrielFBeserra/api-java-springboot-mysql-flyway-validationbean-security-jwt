package com.hospital.api.entities;

import com.hospital.api.DTO.paciente.PacienteCreateDTO;
import com.hospital.api.DTO.paciente.PacientePutDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Pacientes")
@Table(name = "pacientes")
public class Paciente {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private boolean status = true;

    @Embedded
    private Endereco endereco;

    public Paciente(PacienteCreateDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.cpf = dados.cpf();
        this.endereco = new Endereco(dados.endereco());
    }

    public void desativarPaciente() {
        this.status = false;
    }

    public void atualizarDadosPaciente(PacientePutDTO dados) {
        if (dados.name() != null) {
            this.nome = dados.name();
        }
        if (dados.telefone() != null) {
            this.telefone = dados.telefone();
        }
        if (dados.endereco() != null) {
            this.endereco = dados.endereco();
        }

    }

    public void ativarPaciente() {
        this.status = true;
    }
}
