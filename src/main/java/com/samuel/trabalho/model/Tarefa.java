package com.samuel.trabalho.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "tarefas")
@Data
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "data_entrega", nullable = false)
    private Date dataEntrega;

    @Column(name = "responsavel", nullable = false)
    private String responsavel;
}
