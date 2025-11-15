package com.example.Confeitaria.service;

import com.example.Confeitaria.dto.request.BoloAtualizarDTORequest;
import com.example.Confeitaria.dto.request.BoloDTORequest;
import com.example.Confeitaria.dto.response.BoloAtualizadoDTOResponse;
import com.example.Confeitaria.dto.response.BoloDTOResponse;
import com.example.Confeitaria.dto.response.IngredienteDTOResponse;
import com.example.Confeitaria.dto.response.UsuarioDTOResponse;
import com.example.Confeitaria.entity.Bolo;
import com.example.Confeitaria.entity.Ingrediente;
import com.example.Confeitaria.enums.Status;
import com.example.Confeitaria.repository.BoloRepository;
import com.example.Confeitaria.repository.IngredienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoloService {

    private BoloRepository boloRepository;
    private IngredienteRepository ingredienteRepository;

    public BoloService(BoloRepository boloRepository, IngredienteRepository ingredienteRepository) {
        this.boloRepository = boloRepository;
        this.ingredienteRepository = ingredienteRepository;
    }

    public List<BoloDTOResponse> listarBolos() {
        return boloRepository.findAll()
                .stream()
                .map(bolo -> new BoloDTOResponse(
                        bolo.getId(),
                        bolo.getNome(),
                        bolo.getDescricao(),
                        bolo.getStatus(),
                        bolo.getIngredientes().stream()
                                .map(ingrediente -> new IngredienteDTOResponse(
                                        ingrediente.getId(),
                                        ingrediente.getNome(),
                                        ingrediente.getQuantidade(),
                                        ingrediente.getStatus(),
                                        ingrediente.getBolo().getId()
                                )).toList()
                )).toList();
    }

    public BoloDTOResponse listarPorBoloId(Integer boloId) {
        Bolo bolo = boloRepository.findById(boloId).orElse(null);
        if (bolo == null) {
            return null;
        }else {

            List<IngredienteDTOResponse> ingredienteDTO = bolo.getIngredientes()
                    .stream()
                    .map(ingrediente -> new IngredienteDTOResponse(
                            ingrediente.getId(),
                            ingrediente.getNome(),
                            ingrediente.getQuantidade(),
                            ingrediente.getStatus(),
                            ingrediente.getBolo().getId()
                    ))
                    .toList();

            return new BoloDTOResponse(
                    bolo.getId(),
                    bolo.getNome(),
                    bolo.getDescricao(),
                    bolo.getStatus(),
                    ingredienteDTO
            );

        }
    }

    @Transactional
    public BoloDTOResponse criarBolo(BoloDTORequest boloDTORequest) {
        Bolo bolo = new Bolo();
        bolo.setNome(boloDTORequest.getNome());
        bolo.setDescricao(boloDTORequest.getDescricao());
        bolo.setStatus(Status.ATIVO);

        Bolo boloSalvo = boloRepository.save(bolo);

        List<Ingrediente> ingredientes = boloDTORequest.getIngredientes()
                .stream()
                .map(request -> {
                    Ingrediente ingrediente = new Ingrediente();
                    ingrediente.setNome(request.getNome());
                    ingrediente.setQuantidade(request.getQuantidade());
                    ingrediente.setStatus(Status.ATIVO);
                    ingrediente.setBolo(boloSalvo);
                    return ingrediente;
                })
                .toList();

        ingredienteRepository.saveAll(ingredientes);

        List<IngredienteDTOResponse> ingredienteDTO = ingredientes.stream()
                .map(ingrediente -> new IngredienteDTOResponse(
                        ingrediente.getId(),
                        ingrediente.getNome(),
                        ingrediente.getQuantidade(),
                        ingrediente.getStatus(),
                        boloSalvo.getId()
                ))
                .toList();

        return new BoloDTOResponse(
                boloSalvo.getId(),
                boloSalvo.getNome(),
                boloSalvo.getDescricao(),
                boloSalvo.getStatus(),
                ingredienteDTO
        );
    }

    @Transactional
    public BoloAtualizadoDTOResponse atualizarBolo(Integer boloId, BoloAtualizarDTORequest boloAtualizarDTORequest) {
        Bolo bolo = boloRepository.findById(boloId)
                .orElseThrow(() -> new RuntimeException("Bolo não encontrado"));

            bolo.setNome(boloAtualizarDTORequest.getNome());
            bolo.setDescricao(boloAtualizarDTORequest.getDescricao());

            Bolo boloAtualizado  = boloRepository.save(bolo);

            return new BoloAtualizadoDTOResponse(
                    boloAtualizado.getId(),
                    boloAtualizado.getNome(),
                    boloAtualizado.getDescricao(),
                    boloAtualizado.getStatus()
            );

    }

    @Transactional
    public void deletarBolo(Integer boloId) {
        boloRepository.apagarBolo(boloId);
    }
}
