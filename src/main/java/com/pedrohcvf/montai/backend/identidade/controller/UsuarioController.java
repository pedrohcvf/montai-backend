package com.pedrohcvf.montai.backend.identidade.controller;

import com.pedrohcvf.montai.backend.identidade.dto.CadastroUsuarioRequest;
import com.pedrohcvf.montai.backend.identidade.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> cadastrar(@RequestBody @Valid CadastroUsuarioRequest request){
        UUID id = usuarioService.cadastrar(request);
        URI local = URI.create("/usuarios/" + id);
        return ResponseEntity.created(local).build();
    }
}
