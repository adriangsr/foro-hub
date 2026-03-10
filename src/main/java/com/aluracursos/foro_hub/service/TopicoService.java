package com.aluracursos.foro_hub.service;

import com.aluracursos.foro_hub.domain.topico.*;
import com.aluracursos.foro_hub.infra.exception.DuplicadoException;
import com.aluracursos.foro_hub.infra.exception.RecursoNotFoundException;
import com.aluracursos.foro_hub.repository.TopicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository topicoRepository;

    @Transactional
    public DatosDetalleTopico registrar(DatosRegistrarTopico datos) {
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new DuplicadoException("Ya existe un tópico con el mismo título y mensaje.");
        }

        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());

        topicoRepository.save(topico);
        return new DatosDetalleTopico(topico);
    }

    @Transactional(readOnly = true)
    public Page<DatosListadoTopico> listar(Pageable pageable) {
        return topicoRepository.findAll(pageable)
                .map(DatosListadoTopico::new);
    }

    @Transactional(readOnly = true)
    public DatosDetalleTopico obtenerPorId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Tópico no encontrado con id: " + id));
        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public DatosDetalleTopico actualizar(Long id, DatosActualizarTopico datos) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Tópico no encontrado con id: " + id));

        // Validar duplicado solo si cambia título o mensaje
        String nuevoTitulo = (datos.titulo() != null && !datos.titulo().isBlank()) ? datos.titulo() : topico.getTitulo();
        String nuevoMensaje = (datos.mensaje() != null && !datos.mensaje().isBlank()) ? datos.mensaje() : topico.getMensaje();

        if (topicoRepository.existsByTituloAndMensajeAndIdNot(nuevoTitulo, nuevoMensaje, id)) {
            throw new DuplicadoException("Ya existe un tópico con el mismo título y mensaje.");
        }

        topico.actualizarDatos(datos);
        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new RecursoNotFoundException("Tópico no encontrado con id: " + id);
        }
        topicoRepository.deleteById(id);
    }
}
