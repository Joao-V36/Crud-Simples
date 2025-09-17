package com.example.crudzin.Controller;

import com.example.crudzin.DTO.TarefaDTO;
import com.example.crudzin.Model.Tarefa;
import com.example.crudzin.Service.TarefaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    //Mapeando os métodos Http da aplicação
    @GetMapping
    public List<Tarefa> listar() {
        return service.listarTodas();
    }

    @GetMapping("/tarefas/ {id}")
    public Tarefa buscar(@PathVariable Long id) {
        return service.buscarPorId(id).orElseThrow(()-> new RuntimeException("Tarefa não encontrada"));
    }

    @PostMapping
    public Tarefa criar (@RequestBody TarefaDTO dto){
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setConcluida(dto.isConcluido());
        return service.salvar(tarefa);
    }

    @PutMapping("/tarefas/{id}")
    public Tarefa atualizar(@PathVariable long id, @RequestBody TarefaDTO dto){
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setConcluida(dto.isConcluido());
        return service.atualizar(id, tarefa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable long id){
        service.deletar(id);
    }
}
