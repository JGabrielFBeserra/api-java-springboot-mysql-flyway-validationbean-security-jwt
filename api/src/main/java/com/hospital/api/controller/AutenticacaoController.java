package com.hospital.api.controller;


import com.hospital.api.DTO.usuario.UsuarioLoginDTO;
import com.hospital.api.entities.Usuario;
import com.hospital.api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService jwt;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid UsuarioLoginDTO dados){

        var token = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());


        var autenticacao = manager.authenticate(token);

        return ResponseEntity.ok(jwt.gerarToken((Usuario) autenticacao.getPrincipal()));

    }
}
