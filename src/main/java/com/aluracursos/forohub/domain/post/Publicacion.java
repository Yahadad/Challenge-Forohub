package com.aluracursos.forohub.domain.post;

import com.aluracursos.forohub.domain.user.Usuario;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Column;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity(name = "Publicacion")
@Table(name = "publicaciones")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@EqualsAndHashCode(of = "id")

public class Publicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Enumerated(value = EnumType.STRING)
    private Curso curso;

    @Enumerated(value = EnumType.STRING)
    @Column(name = "tipo_de_publicacion")
    private TipoDePublicacion tipoDePublicacion;

    @Enumerated(value = EnumType.STRING)
    @Column(name = "estado_de_la_publicacion")
    private EstadoDeLaPublicacion estadoDeLaPublicacion;

    @Column(name = "fecha_de_creacion")
    private LocalDateTime fechaDeCreacion;

    public Publicacion(DtoPostAPublicar dtoPostAPublicar, Usuario usuario) {
        this.titulo = dtoPostAPublicar.titulo();
        this.mensaje = dtoPostAPublicar.mensaje();
        this.usuario = usuario;
        this.curso = dtoPostAPublicar.curso();
        this.tipoDePublicacion = dtoPostAPublicar.tipoDePublicacion();

        this.estadoDeLaPublicacion = EstadoDeLaPublicacion.ABIERTO;

        this.fechaDeCreacion = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    }

    public void actualizarInformacion(DtoPostAActualizar dtoPostAActualizar) {
        // LOS ATRIBUTOS QUE NO SE PUEDEN ACTUALIZAR SON:
        // Id, usuario y fechaDeCreacion
        if (this.titulo != null) {
            this.titulo = dtoPostAActualizar.titulo();
        }
        if (this.mensaje != null) {
            this.mensaje = dtoPostAActualizar.mensaje();
        }
        if (this.curso != null) {
            this.curso = dtoPostAActualizar.curso();
        }
        if (this.tipoDePublicacion != null) {
            this.tipoDePublicacion = dtoPostAActualizar.tipoDePublicacion();
        }
        if (this.estadoDeLaPublicacion != null) {
            this.estadoDeLaPublicacion = dtoPostAActualizar.estadoDeLaPublicacion();
        }
    }
}