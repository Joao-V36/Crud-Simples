package com.example.crudzin.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TarefaDTO {

    @NotBlank(message = "O titulo não pode estar vazio")
    private String titulo;

    private boolean concluido;
}
