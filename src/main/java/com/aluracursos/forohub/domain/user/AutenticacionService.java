package com.aluracursos.forohub.domain.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionService implements UserDetailsService {

    @Autowired
    private UsuarioRepository repositorioDeUsuarios;

    @Override
    public UserDetails loadUserByUsername(String login)
            throws UsernameNotFoundException {

        return repositorioDeUsuarios.findByLogin(login);
    }
}