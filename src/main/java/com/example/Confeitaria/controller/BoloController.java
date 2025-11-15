package com.example.Confeitaria.controller;

import com.example.Confeitaria.dto.request.BoloAtualizarDTORequest;
import com.example.Confeitaria.dto.request.BoloDTORequest;
import com.example.Confeitaria.dto.response.BoloAtualizadoDTOResponse;
import com.example.Confeitaria.dto.response.BoloDTOResponse;
import com.example.Confeitaria.service.BoloService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bolo")
public class BoloController {

    private BoloService boloService;

    public BoloController(BoloService boloService) {
        this.boloService = boloService;
    }

    @GetMapping("/listarBolo")
    public List<BoloDTOResponse> listarBolo() {
        return boloService.listarBolos();
    }

    @GetMapping("/listarPorBoloId/{boloId}")
    public ResponseEntity<BoloDTOResponse> listarPorBoloId(@PathVariable("boloId") Integer boloId) {
        return ResponseEntity.ok(boloService.listarPorBoloId(boloId));
    }

    @PostMapping("/criarBolo")
    public ResponseEntity<BoloDTOResponse> criarBolo(@RequestBody BoloDTORequest boloDTORequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(boloService.criarBolo(boloDTORequest));
    }

    @PutMapping("atualizarPorBoloId/{boloId}")
    public ResponseEntity<BoloAtualizadoDTOResponse> atualizarPorBoloId(@PathVariable("boloId") Integer boloId, @RequestBody BoloAtualizarDTORequest boloAtualizarDTORequest) {
        try{
            BoloAtualizadoDTOResponse boloAtualizado = boloService.atualizarBolo(boloId, boloAtualizarDTORequest);
            return ResponseEntity.ok(boloAtualizado);
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deletarPorUsuarioId/{boloId}")
    public ResponseEntity<Void> deletarPorUsuarioId(@PathVariable("boloId") Integer boloId) {
        try{
            this.boloService.deletarBolo(boloId);
            return ResponseEntity.ok().build();
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
}
