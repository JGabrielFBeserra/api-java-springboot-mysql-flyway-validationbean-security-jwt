package com.hospital.api.controller;

import com.facilitur.api.DTO.medico.*;
import com.hospital.api.DTO.medico.*;
import com.hospital.api.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService service;

    @GetMapping("/all")
    public ResponseEntity<Page<MedicoListDTO>> listAll(@PageableDefault(size = 10, sort = {"nome"}) Pageable pageable) {
        var page = service.listAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping
    public ResponseEntity<Page<MedicoListDTO>> listOn(@PageableDefault(size = 10, sort={"nome"}) Pageable pageable) {
        var page = service.listOn(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping
    public ResponseEntity<MedicoAllDataDTO> cadastrar(@RequestBody @Valid MedicoCreateDTO dados, UriComponentsBuilder uriBuilder) {

        var medico = service.cadastrar(dados);

        var uri = uriBuilder.path("medicos/{id}").buildAndExpand(medico.getId()).toUri();

        return ResponseEntity.created(uri).body(new MedicoAllDataDTO(medico));

    }

    @PutMapping
    public ResponseEntity<MedicoAllDataDTO> atualizar(@RequestBody @Valid MedicoPutDTO dados) {
        var medico = service.atualizar(dados);
        return ResponseEntity.ok(new MedicoAllDataDTO(medico));
    }

    @DeleteMapping("/{id}/hard-delete")
    public ResponseEntity excluir(@PathVariable Long id) {
        service.excluir(id);

        return ResponseEntity.noContent().build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MedicoStatusDTO> desativar(@PathVariable Long id) {
        var medico = service.desativar(id);

        return ResponseEntity.ok(medico);
    }


    @PatchMapping("/{id}")
    public ResponseEntity<MedicoStatusDTO> ativar(@PathVariable Long id){
        var medico = service.ativar(id);
        return ResponseEntity.ok(medico);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoAllDataDTO> detalhar(@PathVariable Long id) {
        var medico = service.detalhar(id);

        return ResponseEntity.ok(medico);
    }

}
