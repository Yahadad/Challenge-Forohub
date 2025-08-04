package com.aluracursos.forohub.domain.post;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/publicaciones")
public class PublicacionController {

    @Autowired
    private PublicacionRepository repositorioDePublicaciones;

    @Autowired
    private PublicacionService publicacionService;

    @Transactional
    @PostMapping
    public ResponseEntity<DtoPostPublicado>
    publicarUnPost(@RequestBody @Valid DtoPostAPublicar dtoPostAPublicar,
                   UriComponentsBuilder uriComponentsBuilder) {

        Publicacion postPublicado = publicacionService.publicarPost(dtoPostAPublicar);

            URI direccion = uriComponentsBuilder
                    .path("/publicaciones/{id}")
                    .buildAndExpand(postPublicado.getId())
                    .toUri();

            return ResponseEntity
                    .created(direccion)
                    .body(new DtoPostPublicado(postPublicado));

        }

    @GetMapping
    public ResponseEntity<Page<DtoPostPublicado>>
    mostrarPublicaciones(Pageable paginable) {

        Page<DtoPostPublicado> pagina = repositorioDePublicaciones
                .findAll(paginable)
                .map(publicacion -> new DtoPostPublicado(publicacion));

        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DtoPostPublicado>
    mostrarUnaPublicacion(@PathVariable Long id) {

        Publicacion publicacionAMostrar = repositorioDePublicaciones
                .getReferenceById(id);

        return ResponseEntity.ok(new DtoPostPublicado(publicacionAMostrar));
    }

    @Transactional
    @PutMapping
    public ResponseEntity<DtoPostPublicado> actualizarUnaPublicacion(
            @RequestBody @Valid DtoPostAActualizar dtoPostAActualizar) {

        Publicacion publicacionActualizada = publicacionService.actualizarPublicacion(dtoPostAActualizar);
            return ResponseEntity.ok(new DtoPostPublicado(publicacionActualizada));
        }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminarUnaPublicacion(@PathVariable Long id) {

        repositorioDePublicaciones.deleteById(id);

        return ResponseEntity.noContent().build();
    }

}

