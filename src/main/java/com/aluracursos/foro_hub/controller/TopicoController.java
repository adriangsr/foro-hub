package com.aluracursos.foro_hub.controller;

import com.aluracursos.foro_hub.domain.topico.*;
import com.aluracursos.foro_hub.service.TopicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
public class TopicoController {

    private final TopicoService topicoService;

    // POST /topicos - Registrar tópico
    @PostMapping
    public ResponseEntity<DatosDetalleTopico> registrar(
            @RequestBody @Valid DatosRegistrarTopico datos,
            UriComponentsBuilder uriBuilder) {

        DatosDetalleTopico detalle = topicoService.registrar(datos);

        URI uri = uriBuilder.path("/topicos/{id}")
                .buildAndExpand(detalle.id())
                .toUri();

        return ResponseEntity.created(uri).body(detalle);
    }

    // GET /topicos - Listar todos los tópicos (con paginación)
    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable pageable) {

        return ResponseEntity.ok(topicoService.listar(pageable));
    }

    // GET /topicos/{id} - Detalle de tópico
    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(topicoService.obtenerPorId(id));
    }

    // PUT /topicos/{id} - Actualizar tópico
    @PutMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarTopico datos) {

        return ResponseEntity.ok(topicoService.actualizar(id, datos));
    }

    // DELETE /topicos/{id} - Eliminar tópico
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}