package com.aluracursos.forohub.domain.post;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PublicacionRepository extends JpaRepository<Publicacion, Long> {

    @Query("""
            SELECT EXISTS(
            SELECT UPPER(publicacion.titulo), UPPER(publicacion.mensaje) FROM Publicacion publicacion
            WHERE
            publicacion.titulo = :titulo
            AND
            publicacion.mensaje = :mensaje)
            """)
    boolean existeAlgunaPublicacionEnLaCualElTituloYElMensajeSeanIgualesAlPostAPublicar(@NotBlank String titulo,
                                                                                        @NotBlank String mensaje);
}