package com.example.crudzin.Service;

import com.example.crudzin.Model.Tarefa;
import com.example.crudzin.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    public Optional<Tarefa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Tarefa salvar(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    public Tarefa atualizar(Long id, Tarefa tarefaAtualizada) {
        return repository.findById(id)
                .map(t -> {
                    t.setTitulo(tarefaAtualizada.getTitulo());
                    t.setConcluida(tarefaAtualizada.isConcluida());
                    return repository.save(t);
                }).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    /*
     *  Se ele encontrar a tarefa (t) ele pega, atualiza o titulo e o boolean para concluida com os valores da tarefaAtualizada.
     * Depois ele salvo no banco (repository.save(t) e devolve a tarefa atualizada

     * Se não encontrar :
     *Ele lança uma exceção dizendo que que o Id não existe (orElseThrow() -> new RuntimeException("mensagen de erro") ) */


    public void deletar(Long id) {
        repository.deleteById(id);
    }
}

