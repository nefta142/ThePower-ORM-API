package com.thepower.thepower.repository;

import com.thepower.thepower.entity.Reproduccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReproduccionRepository
        extends JpaRepository<Reproduccion, Integer> {

    long countByCancion_IdCancion(int idCancion);

}


