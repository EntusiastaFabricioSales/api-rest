package com.fabricio.api_rest.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fabricio.api_rest.models.Tarefa;
import com.fabricio.api_rest.services.TarefasService;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefasService tarefaService;

    @GetMapping
    public ResponseEntity<List<Tarefa>> getAllUsers(){
        List<Tarefa> tarefas = this.tarefaService.listarTodasTarefas();
        return new ResponseEntity<>(tarefas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Tarefa> createUser(@RequestBody Tarefa tarefa){
        Tarefa novaTarefa = tarefaService.criarTarefa(tarefa.getNome(), tarefa.getDataEntrega(), tarefa.getResponsavel());
        return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
    }

    @PutMapping(path = {"/{responsavel}"})
    public ResponseEntity<?> editarTarefaPorResponsavel(@PathVariable String responsavel, @RequestBody Tarefa tarefa) throws Exception {
    Tarefa tarefa_a_mudar = tarefaService.findTarefaByResponsavel(responsavel);

        if (tarefa_a_mudar != null) {
            Long id = tarefa_a_mudar.getId();
            String nome = tarefa.getNome();
            LocalDateTime dataEntrega = tarefa.getDataEntrega();
            String responsavelatualizado = tarefa.getResponsavel();
            
            return ResponseEntity.ok(tarefaService.editarTarefa(id, nome, dataEntrega, responsavelatualizado));
        } 
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Tarefa com responsável '" + responsavel + "' não encontrada.");
        }
    }

    @DeleteMapping(path = {"/{responsavel}"})
    public ResponseEntity<?> deletarTarefaPorResponsavel(@PathVariable String responsavel) 
    {
        Tarefa tarefa_a_deletar = tarefaService.findTarefaByResponsavel(responsavel);

        if (tarefa_a_deletar != null) {
            Long idTarefa = tarefa_a_deletar.getId();
            tarefaService.deletarTarefa(idTarefa);
            
            return ResponseEntity.ok(tarefa_a_deletar);
        } 
        else 
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Tarefa com responsável '" + responsavel + "' não encontrada.");
        }
    }
}
