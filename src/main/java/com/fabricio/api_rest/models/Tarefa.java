package com.fabricio.api_rest.models;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;


@Entity(name="tarefas")
@Table(name="tarefas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;

    private LocalDateTime dataEntrega;

    private String responsavel;

    public Tarefa(String nome, LocalDateTime dataEntrega, String responsavel)
    {
        this.nome = nome;
        this.dataEntrega = dataEntrega;
        this.responsavel = responsavel;
    }
}
