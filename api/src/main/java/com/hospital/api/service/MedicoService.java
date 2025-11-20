package com.hospital.api.service;

import com.facilitur.api.DTO.medico.*;
import com.hospital.api.DTO.medico.*;
import com.hospital.api.entities.Medico;
import com.hospital.api.repository.MedicoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository repository;

    @Transactional
    public Medico cadastrar(MedicoCreateDTO dados){
        Medico medico = new Medico(dados);
        repository.save(medico);
        return medico;
    }


    public Page<MedicoListDTO> listAll(Pageable pageable) {
        return repository.findAll(pageable).map(MedicoListDTO::new);
    }

    public Page<MedicoListDTO> listOn(Pageable pageable) {
        return repository.findAllByStatusTrue(pageable).map(MedicoListDTO::new);
    }

    @Transactional
    public Medico atualizar(MedicoPutDTO dados) {
        var medico = repository.getReferenceById(dados.id());
        medico.atualizarDadosMedico(dados);
        return medico;

    }

    @Transactional
    public void excluir(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public MedicoStatusDTO desativar(Long id) {
        var medico = repository.getReferenceById(id);
        medico.desativarMedico();
        return new MedicoStatusDTO(medico);

    }

    @Transactional
    public MedicoStatusDTO ativar(Long id) {
        var medico = repository.getReferenceById(id);
        medico.ativar();
        return new MedicoStatusDTO(medico);
    }

    public MedicoAllDataDTO detalhar(Long id) {
        var medico = repository.getReferenceById(id);
        return new MedicoAllDataDTO(medico);
    }
}
