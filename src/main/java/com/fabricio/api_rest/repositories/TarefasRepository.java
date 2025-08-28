package com.fabricio.api_rest.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fabricio.api_rest.models.*;

@Repository
public interface TarefasRepository extends JpaRepository<Tarefa, Long>
{
    Optional<Tarefa> findByResponsavel(String responsavel);
}
