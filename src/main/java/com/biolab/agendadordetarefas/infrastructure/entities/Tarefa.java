package com.biolab.agendadordetarefas.infrastructure.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/*
*Estou utilizando o lombok para facilitar a construção dos construtores
*e dos Getters e Setters, juntamente com o validation para ficar mais fácil de
*organizar as configurações das variáveis
*/
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table
@Entity
public class Usuario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    private String nome;

    @Email
    @Column(unique = true, comment="Esse e-mail já está cadastrado")
    private String email;

    @Size(max=100, message="A sua senha deve conter no máximo 100 caractéres")
    private String texto;

    // Boolean para verificar se a tarefa foi realizada ou não
    private boolean realizado;
}

