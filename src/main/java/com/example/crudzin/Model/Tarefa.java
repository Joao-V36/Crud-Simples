package com.example.crudzin.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

// Criando a tabela no banco
@Entity
@Getter @Setter  // Anotação Lombock que gera os getters e setters sem precisar escreve-los. Código fica mais limpo
public class Tarefa {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    public Long id;
    private String titulo;
    private boolean concluida;

}
