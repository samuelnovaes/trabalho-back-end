package com.samuel.trabalho.service;

import com.samuel.trabalho.exception.ResponseException;
import com.samuel.trabalho.model.Tarefa;
import com.samuel.trabalho.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {
    private final ResponseException notFoundException = new ResponseException("Tarefa não encontrada", HttpStatus.NOT_FOUND);

    @Autowired
    private TarefaRepository tarefaRepository;

    public Tarefa create(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> findAll() {
        return tarefaRepository.findAll();
    }

    public Tarefa findById(long id) {
        return tarefaRepository.findById(id).orElseThrow(() -> notFoundException);
    }

    public Tarefa delete(long id) {
        var tarefa = tarefaRepository.findById(id).orElseThrow(() -> notFoundException);
        tarefaRepository.deleteById(id);
        return tarefa;
    }

    public Tarefa update(long id, Tarefa tarefa) {
        var tarefaEncontrada = tarefaRepository.findById(id).orElseThrow(() -> notFoundException);
        var nome = tarefa.getNome();
        var dataEntrega = tarefa.getDataEntrega();
        var responsavel = tarefa.getResponsavel();
        if(nome != null) tarefaEncontrada.setNome(nome);
        if(dataEntrega != null) tarefaEncontrada.setDataEntrega(dataEntrega);
        if(responsavel != null) tarefaEncontrada.setResponsavel(responsavel);
        return tarefaRepository.save(tarefaEncontrada);
    }
}
