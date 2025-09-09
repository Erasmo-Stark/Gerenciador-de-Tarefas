
/*
Aluno: Erasmo Rodrigues De Miranda Junior
RU: 4841684
*/


package com.erasmo.apitrabalho.repository;

import com.erasmo.apitrabalho.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TarefaRepositorio extends JpaRepository<Tarefa, Long> {
    
}
