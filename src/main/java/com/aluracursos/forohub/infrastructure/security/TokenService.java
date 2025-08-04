package com.aluracursos.forohub.infrastructure.security;

import com.aluracursos.forohub.domain.user.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generarToken(Usuario usuario) {
        try {
            Algorithm algoritmo = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withSubject(usuario.getLogin())
                    .withExpiresAt(fechaDeExpiracion())
                    .withIssuer("API Forohub")
                    .sign(algoritmo);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Ocurrió un error al momento de generar el JWT", exception);
        }
    }

    private Instant fechaDeExpiracion() {
        return LocalDateTime.now().plusHours(1).toInstant(ZoneOffset.of("-06:00"));
    }

    public String obtenerLoginAPartirDeUnJwt(String jwt) {
        try {
            Algorithm algoritmo = Algorithm.HMAC256(secret);
            return JWT.require(algoritmo)
                    .withIssuer("API Forohub")
                    .build()
                    .verify(jwt)
                    .getSubject();
        } catch (JWTVerificationException exception) {
            throw new RuntimeException("Ocurrió un error al momento de decodificar el JWT", exception);
        }
    }
}