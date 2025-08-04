package com.aluracursos.forohub.domain.user;

import com.aluracursos.forohub.infrastructure.security.DtoJwt;
import com.aluracursos.forohub.infrastructure.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<DtoJwt>
    iniciarSesion(@RequestBody @Valid DtoAutenticacionUsuario datos) {

        UsernamePasswordAuthenticationToken authenticationToken = new
                UsernamePasswordAuthenticationToken(datos.login(), datos.contrasena());

        Authentication autenticacion = authenticationManager
                .authenticate(authenticationToken);

        String Jwt = tokenService
                .generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new DtoJwt(Jwt));
    }

}