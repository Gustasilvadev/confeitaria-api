package com.example.Confeitaria.entity;

import com.example.Confeitaria.converter.StatusConverter;
import com.example.Confeitaria.enums.Status;
import jakarta.persistence.*;

@Entity
@Table(name="ingrediente")
public class Ingrediente {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="ingrediente_id")
    private Integer id;

    @Column(name="ingrediente_nome")
    private String nome;

    @Column(name="ingrediente_quantidade")
    private String quantidade;

    @Column(name="ingrediente_status")
    @Convert(converter = StatusConverter.class)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "bolo_id")
    private Bolo bolo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Bolo getBolo() {
        return bolo;
    }

    public void setBolo(Bolo bolo) {
        this.bolo = bolo;
    }
}
