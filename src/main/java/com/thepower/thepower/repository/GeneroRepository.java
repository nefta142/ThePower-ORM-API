package com.thepower.thepower.repository;

import com.thepower.thepower.entity.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeneroRepository
        extends JpaRepository<Genero, Integer> {

    boolean existsByTipoIgnoreCase(String tipo);

}

