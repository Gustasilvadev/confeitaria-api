package com.example.Confeitaria.controller;

import com.example.Confeitaria.dto.request.IngredienteAtualizarDTORequest;
import com.example.Confeitaria.dto.request.IngredienteDTORequest;
import com.example.Confeitaria.dto.response.IngredienteAtualizadoDTOResponse;
import com.example.Confeitaria.dto.response.IngredienteDTOResponse;
import com.example.Confeitaria.service.IngredienteService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {

    private IngredienteService ingredienteService;

    public IngredienteController(IngredienteService ingredienteService) {
        this.ingredienteService = ingredienteService;
    }

    @GetMapping("/listarIngrediente")
    public List<IngredienteDTOResponse> listarIngredientes() {
        return ingredienteService.listar();
    }

    @GetMapping("/listarPorIngredienteId/{ingredienteId}")
    public ResponseEntity<IngredienteDTOResponse> listarPorIngredienteId(@PathVariable("ingredienteId") Integer ingredienteId) {
        return ResponseEntity.ok(ingredienteService.listarPorIngredienteId(ingredienteId));
    }

    @PostMapping("/criarIngrediente")
    public ResponseEntity<IngredienteDTOResponse> criarIngrediente(@RequestBody IngredienteDTORequest ingredienteDTORequest, Integer boloId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ingredienteService.criarIngrediente(ingredienteDTORequest, boloId));
    }

    @PutMapping("/atualizarPorIngredienteId/{ingredienteId}")
    public ResponseEntity<IngredienteAtualizadoDTOResponse> atualizarIngrediente(@PathVariable Integer ingredienteId, @RequestBody IngredienteAtualizarDTORequest ingredienteAtualizarDTORequest) {
        try{
            IngredienteAtualizadoDTOResponse ingredienteAtualizado = ingredienteService.atualizarIngrediente(ingredienteId, ingredienteAtualizarDTORequest);
            return ResponseEntity.ok(ingredienteAtualizado);
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deletarPorIngredienteId/{ingredienteId}")
    public ResponseEntity<Void> deletarIngrediente(@PathVariable Integer ingredienteId) {
        try{
            this.ingredienteService.excluirIngrediente(ingredienteId);
            return ResponseEntity.noContent().build();
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
}
