package com.hospital.api.service;

import com.hospital.api.DTO.paciente.*;
import com.hospital.api.DTO.paciente.*;
import com.hospital.api.entities.Paciente;
import com.hospital.api.repository.PacienteRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repository;

    @Transactional
    public Paciente cadastrar(PacienteCreateDTO dados) {
        Paciente paciente = new Paciente(dados);
        repository.save(paciente);
        return paciente;
    }

    public Page<PacienteListDTO> listAll(@PageableDefault Pageable pageable) {
        return repository.findAll(pageable).map(PacienteListDTO::new);
    }

    public Page<PacienteListDTO> listOn(Pageable pageable) {
        return repository.findAllByStatusTrue(pageable).map(PacienteListDTO::new);
    }

    @Transactional
    public void excluir(Long id) {
        repository.deleteById(id);

    }

    @Transactional
    public PacienteStatusDTO desativar(Long id) {
        var paciente = repository.getReferenceById(id);
        paciente.desativarPaciente();

        return new PacienteStatusDTO(paciente);
    }

    @Transactional
    public Paciente atualizar(@Valid PacientePutDTO dados) {
        var paciente = repository.getReferenceById(dados.id());
        paciente.atualizarDadosPaciente(dados);
        return paciente;

    }

    @Transactional
    public PacienteStatusDTO ativar(Long id) {
        var paciente = repository.getReferenceById(id);
        paciente.ativarPaciente();
        return new PacienteStatusDTO(paciente);
    }

    public PacienteAllDataDTO detalhar(Long id) {
        var paciente = repository.getReferenceById(id);

        return new PacienteAllDataDTO(paciente);
    }
}
