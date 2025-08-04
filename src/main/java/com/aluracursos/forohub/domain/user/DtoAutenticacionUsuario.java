package com.aluracursos.forohub.domain.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DtoAutenticacionUsuario(
        @NotBlank @Email String login,
        @NotBlank String contrasena
) {}