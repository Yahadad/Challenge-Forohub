package com.aluracursos.forohub.domain.post;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record DtoPostPublicado(

        @JsonProperty(value = "id_de_la_publicacion", index = 1)
        Long idDeLaPublicacion,

        @JsonProperty(value = "fecha_de_creacion", index = 2)
        LocalDateTime fechaDeCreacion,

        @JsonProperty(index = 3)
        Curso curso,

        @JsonProperty(value = "tipo_de_publicacion", index = 4)
        TipoDePublicacion tipoDePublicacion,

        @JsonProperty(value = "estado_de_la_publicacion", index = 5)
        EstadoDeLaPublicacion estadoDeLaPublicacion,

        @JsonProperty(index = 6)
        String usuario,

        @JsonProperty(index = 7)
        String titulo,

        @JsonProperty(index = 8)
        String mensaje

        ) {
    public DtoPostPublicado(Publicacion publicacion) {
        this(
                publicacion.getId(),
                publicacion.getFechaDeCreacion(),
                publicacion.getCurso(),
                publicacion.getTipoDePublicacion(),
                publicacion.getEstadoDeLaPublicacion(),
                publicacion.getUsuario().getLogin(),
                publicacion.getTitulo(),
                publicacion.getMensaje()

        );
    }
}