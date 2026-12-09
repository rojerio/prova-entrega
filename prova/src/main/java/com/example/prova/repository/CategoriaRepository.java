package com.example.prova.repository;

import com.example.prova.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findBycategoriaId(Long categoriaId);


    @Query("""
            SELECT COUNT(a) FROM Categoria a
            WHERE a.id =  :categoriaId
            """)
        // @Param("x") liga o parâmetro do método ao ":x" da consulta.
        // Retorna a quantidade de conflitos: se for maior que 0, há conflito.
    long contarConflitos(@Param("categoriaId") Long categoriaId,
                         @Param("idIgnorado") Long idIgnorado);
}
