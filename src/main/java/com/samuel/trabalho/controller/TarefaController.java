package com.samuel.trabalho.controller;

import com.samuel.trabalho.model.Tarefa;
import com.samuel.trabalho.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public Tarefa create(@RequestBody Tarefa tarefa) {
        return tarefaService.create(tarefa);
    }

    @GetMapping
    public List<Tarefa> findAll() {
        return tarefaService.findAll();
    }

    @GetMapping("/{id}")
    public Tarefa findById(@PathVariable long id) {
        return tarefaService.findById(id);
    }

    @PutMapping("/{id}")
    public Tarefa update(@PathVariable long id, @RequestBody Tarefa tarefa) {
        return tarefaService.update(id, tarefa);
    }

    @DeleteMapping("/{id}")
    public Tarefa delete(@PathVariable long id) {
        return tarefaService.delete(id);
    }
}
