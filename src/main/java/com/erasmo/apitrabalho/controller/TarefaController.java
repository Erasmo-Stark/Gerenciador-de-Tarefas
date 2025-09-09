
/*
Aluno: Erasmo Rodrigues De Miranda Junior
RU: 4841684
*/

package com.erasmo.apitrabalho.controller;

import com.erasmo.apitrabalho.model.Tarefa;
import com.erasmo.apitrabalho.repository.TarefaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepositorio repositorio;

    // Criar 
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return repositorio.save(tarefa);
    }

    // Listar 
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return repositorio.findAll();
    }

    // Buscar ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(tarefa -> ResponseEntity.ok().body(tarefa))
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar tarefa
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa detalhes) {
        return repositorio.findById(id)
                .map(tarefa -> {
                    tarefa.setNome(detalhes.getNome());
                    tarefa.setDataEntrega(detalhes.getDataEntrega());
                    tarefa.setResponsavel(detalhes.getResponsavel());
                    Tarefa atualizada = repositorio.save(tarefa);
                    return ResponseEntity.ok().body(atualizada);
                }).orElse(ResponseEntity.notFound().build());
    }

    // Deletar 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(tarefa -> {
                    repositorio.delete(tarefa);
                    return ResponseEntity.noContent().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
