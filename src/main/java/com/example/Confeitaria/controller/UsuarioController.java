package com.example.Confeitaria.controller;

import com.example.Confeitaria.dto.request.UsuarioAtualizarDTORequest;
import com.example.Confeitaria.dto.request.UsuarioDTORequest;
import com.example.Confeitaria.dto.request.UsuarioLoginDTORequest;
import com.example.Confeitaria.dto.response.JwtTokenDTOResponse;
import com.example.Confeitaria.dto.response.UsuarioDTOResponse;
import com.example.Confeitaria.service.UsuarioService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {

    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/listarUsuario")
    public List<UsuarioDTOResponse> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/listarPorUsuarioId/{usuarioId}")
    public ResponseEntity<UsuarioDTOResponse> listarPorUsuarioId(@PathVariable("usuarioId") Integer usuarioId) {
        return ResponseEntity.ok(usuarioService.buscarPorUsuarioId(usuarioId));
    }

    @PostMapping("/criarUsuario")
    public ResponseEntity<UsuarioDTOResponse> criarUsuario(@RequestBody UsuarioDTORequest usuarioDTORequest) {
        usuarioService.criarUsuario(usuarioDTORequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/autenticarUsuario")
    public ResponseEntity<JwtTokenDTOResponse> autenticarUsuario(@RequestBody UsuarioLoginDTORequest usuarioLoginDTORequest) {
        JwtTokenDTOResponse token = usuarioService.autenticarUsuario(usuarioLoginDTORequest);
        return ResponseEntity.ok(token);
    }


    @PutMapping("/atualizarPorUsuarioId/{usuarioId}")
    public ResponseEntity<UsuarioDTOResponse> atualizarUsuario(@PathVariable Integer usuarioId,@RequestBody UsuarioAtualizarDTORequest usuarioAtualizarDTORequest) {
        try{
            UsuarioDTOResponse usuarioAtualizado = usuarioService.atualizarUsuario(usuarioId, usuarioAtualizarDTORequest);
            return ResponseEntity.ok(usuarioAtualizado);
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deletarPorUsuarioId/{usuarioId}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Integer usuarioId) {
        try{
            this.usuarioService.excluirUsuario(usuarioId);
            return ResponseEntity.noContent().build();
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
}
