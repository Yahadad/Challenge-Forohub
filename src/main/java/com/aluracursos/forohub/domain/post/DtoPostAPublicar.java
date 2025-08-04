package com.aluracursos.forohub.domain.post;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DtoPostAPublicar(

        @NotNull @JsonAlias("usuario_id")
        Long usuarioId,

        @NotNull Curso curso,

        @NotNull @JsonAlias("tipo_de_publicacion")
        TipoDePublicacion tipoDePublicacion,

        @NotBlank String titulo,

        @NotBlank String mensaje

) {}