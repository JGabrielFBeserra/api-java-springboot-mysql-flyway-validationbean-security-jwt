package com.hospital.api.controller;

import com.facilitur.api.DTO.paciente.*;
import com.hospital.api.DTO.paciente.*;
import com.hospital.api.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping
    public ResponseEntity<PacienteAllDataDTO> cadastrar(@RequestBody @Valid PacienteCreateDTO dados, UriComponentsBuilder uriBuilder) {
        var paciente = service.cadastrar(dados);

        var uri = uriBuilder.path("pacientes/{id}").buildAndExpand(paciente.getId()).toUri();
        return ResponseEntity.created(uri).body(new PacienteAllDataDTO(paciente));
    }

    @PatchMapping("/{id}/ativar")
    public ResponseEntity<PacienteStatusDTO> ativar(@PathVariable Long id){
        var paciente = service.ativar(id);
        return ResponseEntity.ok(paciente);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<PacienteListDTO>> listAll(@PageableDefault(size = 10, sort = {"nome"}) Pageable pageable) {
        var page = service.listAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping
    public ResponseEntity<Page<PacienteListDTO>> listOn(@PageableDefault(size = 10, sort = {"nome"}) Pageable pageable) {
        var page = service.listAll(pageable);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    public ResponseEntity<PacienteAllDataDTO> atualizar(@RequestBody @Valid PacientePutDTO dados) {
        var paciente = service.atualizar(dados);
        return ResponseEntity.ok(new PacienteAllDataDTO(paciente));
    }

    @DeleteMapping("/{id}/hard-delete")
    public ResponseEntity excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id){
        var paciente = service.detalhar(id);
        return ResponseEntity.ok(paciente);
    }


    @PatchMapping("/{id}/desativar")
    public ResponseEntity<PacienteStatusDTO> desativar(@PathVariable Long id){
        var paciente = service.desativar(id);

        return ResponseEntity.ok(paciente);

    }

    }