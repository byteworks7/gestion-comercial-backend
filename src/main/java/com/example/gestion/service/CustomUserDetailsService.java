package com.example.gestion.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.example.gestion.entity.Rol;
import com.example.gestion.entity.Usuario;
import com.example.gestion.entity.UsuarioRol;
import com.example.gestion.repository.RolRepository;
import com.example.gestion.repository.UsuarioRepository;
import com.example.gestion.repository.UsuarioRolRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioRolRepository usuarioRolRepository;
    private final RolRepository rolRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository,
                                    UsuarioRolRepository usuarioRolRepository,
                                    RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioRolRepository = usuarioRolRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        if (usuario.getEstado() == null || !usuario.getEstado()) {
            throw new UsernameNotFoundException("Usuario inactivo");
        }

        List<UsuarioRol> usuarioRoles = usuarioRolRepository.findByIdUsuario(usuario.getIdUsuario());

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        for (UsuarioRol usuarioRol : usuarioRoles) {
            Rol rol = rolRepository.findById(usuarioRol.getIdRol())
                    .orElseThrow(() -> new UsernameNotFoundException("Rol no encontrado"));

            authorities.add(new SimpleGrantedAuthority("ROLE_" + rol.getNombre()));
        }

        return new User(
                usuario.getUsername(),
                usuario.getPassword(),
                authorities
        );
    }
}