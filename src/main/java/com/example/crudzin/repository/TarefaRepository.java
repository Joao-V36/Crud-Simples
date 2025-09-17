package com.example.crudzin.repository;

import com.example.crudzin.Model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

//Criando a comunicação com o banco de dados
public interface TarefaRepository extends JpaRepository<Tarefa,Long> {
}
