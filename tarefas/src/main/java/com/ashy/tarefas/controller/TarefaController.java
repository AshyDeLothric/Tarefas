package com.ashy.tarefas.controller;

import com.ashy.tarefas.model.Tarefa;
import com.ashy.tarefas.repository.TarefaRepository;
import com.ashy.tarefas.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final TarefaRepository repo;

    public TarefaController(TarefaRepository repo) {
        this.repo = repo;
    }

    // Criar tarefa
    @PostMapping
    public ResponseEntity<Tarefa> create(@RequestBody Tarefa tarefa) {
        Tarefa saved = repo.save(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Listar todas
    @GetMapping
    public List<Tarefa> findAll() {
        return repo.findAll();
    }

    // Buscar por id
    @GetMapping("/{id}")
    public Tarefa findById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada com id " + id));
    }

    // Atualizar por id
    @PutMapping("/{id}")
    public Tarefa update(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        Tarefa t = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada com id " + id));

        if (tarefaAtualizada.getNome() != null) t.setNome(tarefaAtualizada.getNome());
        if (tarefaAtualizada.getDataEntrega() != null) t.setDataEntrega(tarefaAtualizada.getDataEntrega());
        if (tarefaAtualizada.getResponsavel() != null) t.setResponsavel(tarefaAtualizada.getResponsavel());

        return repo.save(t);
    }

    // Deletar por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Tarefa t = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada com id " + id));
        repo.delete(t);
        return ResponseEntity.noContent().build();
    }
}
