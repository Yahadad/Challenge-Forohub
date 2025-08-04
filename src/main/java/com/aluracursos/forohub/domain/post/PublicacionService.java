package com.aluracursos.forohub.domain.post;

import com.aluracursos.forohub.domain.user.Usuario;
import com.aluracursos.forohub.domain.user.UsuarioRepository;
import com.aluracursos.forohub.infrastructure.exceptions.ForohubValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PublicacionService {

    @Autowired
    private UsuarioRepository repositorioDeUsuarios;

    @Autowired
    private PublicacionRepository repositorioDePublicaciones;

    public Publicacion publicarPost(DtoPostAPublicar dtoPostAPublicar) {

        Optional<Usuario> usuarioABuscar = repositorioDeUsuarios
                .findById(dtoPostAPublicar.usuarioId());

        if (usuarioABuscar.isPresent()) {

            Usuario usuarioQuePublicaElPost = usuarioABuscar.get();

            Publicacion postAPublicar = new Publicacion(dtoPostAPublicar,
                    usuarioQuePublicaElPost);

            String tituloEnMayusculas = postAPublicar.getTitulo().toUpperCase();
            String mensajeEnMayusculas = postAPublicar.getMensaje().toUpperCase();

            if (repositorioDePublicaciones
                    .existeAlgunaPublicacionEnLaCualElTituloYElMensajeSeanIgualesAlPostAPublicar(tituloEnMayusculas,
                            mensajeEnMayusculas)) {

                throw new ForohubValidationException("Ya existe una publicación " +
                        "con el mismo título y el mismo mensaje");
            }

            repositorioDePublicaciones.save(postAPublicar);
            return postAPublicar;

        } else {
            throw new ForohubValidationException("No existe ningún usuario con el ID dado");
        }

    }

    public Publicacion actualizarPublicacion(DtoPostAActualizar dtoPostAActualizar) {

        Optional<Publicacion> publicacionABuscar = repositorioDePublicaciones
                .findById(dtoPostAActualizar.id());

        if (publicacionABuscar.isPresent()) {

            Publicacion publicacionAActualizar = publicacionABuscar.get();

            String tituloEnMayusculas = publicacionAActualizar.getTitulo().toUpperCase();
            String mensajeEnMayusculas = publicacionAActualizar.getMensaje().toUpperCase();

            if (repositorioDePublicaciones
                    .existeAlgunaPublicacionEnLaCualElTituloYElMensajeSeanIgualesAlPostAPublicar(tituloEnMayusculas,
                            mensajeEnMayusculas)) {

                throw new ForohubValidationException("Ya existe una publicación " +
                        "con el mismo título y el mismo mensaje");
            }

            publicacionAActualizar.actualizarInformacion(dtoPostAActualizar);
            return publicacionAActualizar;
        } else {
            throw new ForohubValidationException("No existe una publicación con el ID" +
                    "proporcionado");
        }
    }
}
