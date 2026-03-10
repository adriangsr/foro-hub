package com.aluracursos.foro_hub.controller;

import com.aluracursos.foro_hub.domain.usuario.DatosAutenticacion;
import com.aluracursos.foro_hub.domain.usuario.Usuario;
import com.aluracursos.foro_hub.infra.security.DatosTokenJWT;
import com.aluracursos.foro_hub.infra.security.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class AutenticacionController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping
    public ResponseEntity<DatosTokenJWT> autenticar(
            @RequestBody @Valid DatosAutenticacion datos) {

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(datos.login(), datos.clave());

        Authentication authentication = authenticationManager.authenticate(authToken);
        String tokenJWT = tokenService.generarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}
