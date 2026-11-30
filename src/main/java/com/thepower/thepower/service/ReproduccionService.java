package com.thepower.thepower.service;

import com.thepower.thepower.entity.Cancion;
import com.thepower.thepower.entity.Reproduccion;
import com.thepower.thepower.entity.Usuario;
import com.thepower.thepower.repository.CancionRepository;
import com.thepower.thepower.repository.ReproduccionRepository;
import com.thepower.thepower.repository.UsuarioRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
public class ReproduccionService {

    private static final String CLAVE =
            "reproduccionPendiente";

    private final ReproduccionRepository reproduccionRepository;
    private final CancionRepository cancionRepository;
    private final UsuarioRepository usuarioRepository;

    public ReproduccionService(
            ReproduccionRepository reproduccionRepository,
            CancionRepository cancionRepository,
            UsuarioRepository usuarioRepository) {

        this.reproduccionRepository = reproduccionRepository;
        this.cancionRepository = cancionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    private record ReproduccionPendiente(
            int idCancion,
            int idUsuario,
            String token,
            Instant inicio
    ) {}

    @Transactional(readOnly = true)
    public String iniciar(
            int idCancion,
            String email,
            HttpSession session) {

        Cancion cancion = cancionRepository.findById(idCancion)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Canción no encontrada"
                ));

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Usuario no encontrado"
                ));

        String token = UUID.randomUUID().toString();

        synchronized (session) {
            session.setAttribute(
                    CLAVE,
                    new ReproduccionPendiente(
                            cancion.getIdCancion(),
                            usuario.getIdUsuario(),
                            token,
                            Instant.now()
                    )
            );
        }

        return token;
    }

    @Transactional
    public void confirmar(
            int idCancion,
            String email,
            String token,
            HttpSession session) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Usuario no encontrado"
                ));

        synchronized (session) {

            Object valor = session.getAttribute(CLAVE);

            if (!(valor instanceof ReproduccionPendiente pendiente)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "No hay reproducción iniciada"
                );
            }

            if (pendiente.idCancion() != idCancion ||
                    pendiente.idUsuario() != usuario.getIdUsuario() ||
                    !pendiente.token().equals(token)) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Reproducción no válida"
                );
            }

            long segundos = Duration.between(
                    pendiente.inicio(),
                    Instant.now()
            ).getSeconds();

            if (segundos < 30) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Debes escuchar al menos 30 segundos"
                );
            }

            Cancion cancion = cancionRepository.findById(idCancion)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Canción no encontrada"
                    ));

            reproduccionRepository.saveAndFlush(
                    new Reproduccion(usuario, cancion)
            );

            session.removeAttribute(CLAVE);
        }
    }

    @Transactional(readOnly = true)
    public long contar(int idCancion) {

        if (!cancionRepository.existsById(idCancion)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Canción no encontrada"
            );
        }

        return reproduccionRepository
                .countByCancion_IdCancion(idCancion);
    }
}