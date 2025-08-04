package com.aluracursos.forohub.domain.post;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DtoPostAActualizar(

        @NotNull @JsonAlias("id_de_la_publicacion") Long id,

        @NotNull Curso curso,

        @NotNull @JsonAlias("tipo_de_publicacion")
        TipoDePublicacion tipoDePublicacion,

        @NotNull @JsonAlias("estado_de_la_publicacion")
        EstadoDeLaPublicacion estadoDeLaPublicacion,

        @NotBlank String titulo,

        @NotBlank String mensaje

) {}