package com.thepower.thepower.service;

import com.thepower.thepower.dto.GeneroRequestDTO;
import com.thepower.thepower.entity.Genero;
import com.thepower.thepower.repository.GeneroRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GeneroService {

    private final GeneroRepository generoRepository;

    public GeneroService(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    @Transactional(readOnly = true)
    public List<Genero> listar() {
        return generoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Genero obtenerPorId(int id) {
        return generoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Género no encontrado"
                ));
    }

    @Transactional
    public Genero crear(GeneroRequestDTO datos) {

        String tipo = datos.tipo().trim();

        if (generoRepository.existsByTipoIgnoreCase(tipo)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El género ya existe"
            );
        }

        Genero genero = new Genero();
        genero.setTipo(tipo);

        return generoRepository.saveAndFlush(genero);
    }

    @Transactional
    public Genero modificar(int id, GeneroRequestDTO datos) {

        Genero genero = obtenerPorId(id);
        String tipo = datos.tipo().trim();

        if (!genero.getTipo().equalsIgnoreCase(tipo) &&
                generoRepository.existsByTipoIgnoreCase(tipo)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El género ya existe"
            );
        }

        genero.setTipo(tipo);

        return generoRepository.saveAndFlush(genero);
    }

    @Transactional
    public void eliminar(int id) {

        Genero genero = obtenerPorId(id);

        try {
            generoRepository.delete(genero);
            generoRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No se puede eliminar un género con canciones asociadas",
                    e
            );
        }
    }
}


