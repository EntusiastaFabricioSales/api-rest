package com.fabricio.api_rest.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fabricio.api_rest.repositories.TarefasRepository;
import com.fabricio.api_rest.models.Tarefa;


@Service
public class TarefasService {
    @Autowired
    private TarefasRepository repository;

    public List<Tarefa> listarTodasTarefas(){
        return this.repository.findAll();
    }

    public Tarefa findTarefaById(Long id)
     {
        return this.repository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    public Tarefa findTarefaByResponsavel(String responsavel)  
    {
        return this.repository.findByResponsavel(responsavel).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    public Tarefa criarTarefa(String nome, LocalDateTime dataEntrega, String responsavel){
        Tarefa novaTarefa = new Tarefa(nome, dataEntrega, responsavel);
        this.repository.save(novaTarefa);

        return novaTarefa;
    }

    public Tarefa editarTarefa(Long id, String nome, LocalDateTime dataEntrega, String responsavel)
    {
        Tarefa tarefa = findTarefaById(id);

        tarefa.setNome(nome);
        tarefa.setDataEntrega(dataEntrega);
        tarefa.setResponsavel(responsavel);

        return repository.save(tarefa);
    }

    public Tarefa deletarTarefa(Long id) 
    {
        Tarefa tarefa = findTarefaById(id);
        repository.delete(tarefa);

        return tarefa;
    }
}