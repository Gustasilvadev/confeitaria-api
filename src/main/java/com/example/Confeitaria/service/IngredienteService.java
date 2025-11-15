package com.example.Confeitaria.service;

import com.example.Confeitaria.dto.request.IngredienteAtualizarDTORequest;
import com.example.Confeitaria.dto.request.IngredienteDTORequest;
import com.example.Confeitaria.dto.response.BoloDTOResponse;
import com.example.Confeitaria.dto.response.IngredienteAtualizadoDTOResponse;
import com.example.Confeitaria.dto.response.IngredienteDTOResponse;
import com.example.Confeitaria.entity.Bolo;
import com.example.Confeitaria.entity.Ingrediente;
import com.example.Confeitaria.enums.Status;
import com.example.Confeitaria.repository.BoloRepository;
import com.example.Confeitaria.repository.IngredienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredienteService {

    private IngredienteRepository ingredienteRepository;

    private BoloRepository boloRepository;

    public IngredienteService(IngredienteRepository ingredienteRepository, BoloRepository boloRepository) {
        this.ingredienteRepository = ingredienteRepository;
        this.boloRepository = boloRepository;
    }

    public List<IngredienteDTOResponse> listar() {
        return ingredienteRepository.findAll()
                .stream()
                .map(ingrediente -> new IngredienteDTOResponse(
                        ingrediente.getId(),
                        ingrediente.getNome(),
                        ingrediente.getQuantidade(),
                        ingrediente.getStatus(),
                        ingrediente.getBolo().getId()
                ))
                .toList();
    }

    public IngredienteDTOResponse listarPorIngredienteId(Integer ingredienteId) {
        Ingrediente ingrediente = ingredienteRepository.findById(ingredienteId)
                .orElseThrow(() -> new RuntimeException("Ingrediente não encontrado"));

        return new IngredienteDTOResponse(
                ingrediente.getId(),
                ingrediente.getNome(),
                ingrediente.getQuantidade(),
                ingrediente.getStatus(),
                ingrediente.getBolo().getId()
        );
    }

    @Transactional
    public IngredienteDTOResponse criarIngrediente(IngredienteDTORequest ingredienteDTORequest, Integer boloId) {

        Bolo bolo = boloRepository.findById(boloId)
                .orElseThrow(() -> new RuntimeException("Bolo não encontrado"));

        Ingrediente ingrediente = new Ingrediente();
        ingrediente.setNome(ingredienteDTORequest.getNome());
        ingrediente.setQuantidade(ingredienteDTORequest.getQuantidade());
        ingrediente.setStatus(Status.ATIVO);
        ingrediente.setBolo(bolo);

        Ingrediente salvo = ingredienteRepository.save(ingrediente);

        return new IngredienteDTOResponse(
                salvo.getId(),
                salvo.getNome(),
                salvo.getQuantidade(),
                salvo.getStatus(),
                salvo.getBolo().getId()
        );
    }

    @Transactional
    public IngredienteAtualizadoDTOResponse atualizarIngrediente(Integer ingredienteId, IngredienteAtualizarDTORequest ingredienteAtualizarDTORequest) {

        Ingrediente ingrediente = ingredienteRepository.findById(ingredienteId)
                .orElseThrow(() -> new RuntimeException("Ingrediente não encontrado"));

        ingrediente.setNome(ingredienteAtualizarDTORequest.getNome());
        ingrediente.setQuantidade(ingredienteAtualizarDTORequest.getQuantidade());

        Ingrediente atualizado = ingredienteRepository.save(ingrediente);

        List<IngredienteDTOResponse> ingredientesDTO =
                atualizado.getBolo().getIngredientes()
                        .stream()
                        .map(ingredientes -> new IngredienteDTOResponse(
                                ingredientes.getId(),
                                ingredientes.getNome(),
                                ingredientes.getQuantidade(),
                                ingredientes.getStatus(),
                                ingredientes.getBolo().getId()
                        ))
                        .toList();

        BoloDTOResponse boloDTOResponse = new BoloDTOResponse(
                atualizado.getBolo().getId(),
                atualizado.getBolo().getNome(),
                atualizado.getBolo().getDescricao(),
                atualizado.getBolo().getStatus(),
                ingredientesDTO
        );

        return new IngredienteAtualizadoDTOResponse(
                atualizado.getId(),
                atualizado.getNome(),
                atualizado.getQuantidade(),
                atualizado.getStatus(),
                boloDTOResponse
        );
    }

    @Transactional
    public void excluirIngrediente(Integer ingredienteId) {
        ingredienteRepository.apagarIngrediente(ingredienteId);
    }
}
