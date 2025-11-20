package com.hospital.api.entities;
import com.hospital.api.DTO.medico.MedicoCreateDTO;
import com.hospital.api.DTO.medico.MedicoPutDTO;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity(name="medicos")
@Table(name="Medicos")
public class Medico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;
    private String email;
    private String telefone;
    private String crm;

    @Enumerated(EnumType.STRING)
    private MedicoEnum especialidade;

    @Embedded
    private Endereco endereco;


    private boolean status = true;


    public Medico(MedicoCreateDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.crm = dados.crm();
        this.endereco = new Endereco(dados.endereco());
        this.especialidade = dados.especialidade();
        this.status = true;


    }

    public void atualizarDadosMedico(MedicoPutDTO dados) {
        if (dados.name() != null) {
            this.nome = dados.name();
        }
        if ( dados.telefone() != null) {
            this.telefone = dados.telefone();
        }
        if ( dados.endereco() != null) {
            this.endereco.atualizarDadosEndereco(dados.endereco());
        }
    }



    public void desativarMedico() {
        System.out.println(this.status);
        this.status = false;
        System.out.println("desativou");
    }

    public void ativar() {
        this.status = true;
    }
}
