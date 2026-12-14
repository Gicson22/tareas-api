package com.gapsi.tareas.service;

import com.gapsi.tareas.dto.TareaEstadoRequest;
import com.gapsi.tareas.dto.TareaRequest;
import com.gapsi.tareas.dto.TareaResponse;
import com.gapsi.tareas.exception.RecursoNoEncontradoException;
import com.gapsi.tareas.model.Tarea;
import com.gapsi.tareas.repository.TareaRepository;
import com.gapsi.tareas.util.FechaHoraUtil;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<TareaResponse> listarTareas() {
        return tareaRepository.listarTodas()
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    public TareaResponse obtenerPorId(String id) {
        Tarea tarea = buscarTareaExistente(id);
        return mapearAResponse(tarea);
    }

    public TareaResponse crearTarea(TareaRequest request) {
        Tarea nuevaTarea = new Tarea();
        nuevaTarea.setTitulo(request.getTitulo().trim());
        nuevaTarea.setDescripcion(request.getDescripcion() != null ? request.getDescripcion().trim() : "");
        nuevaTarea.setCompletada(false);
        nuevaTarea.setFechaCreacion(FechaHoraUtil.formatearFechaActual());
        nuevaTarea.setHoraCreacion(FechaHoraUtil.formatearHoraActual());

        Tarea guardada = tareaRepository.guardar(nuevaTarea);
        return mapearAResponse(guardada);
    }

    public TareaResponse actualizarTarea(String id, TareaRequest request) {
        Tarea tarea = buscarTareaExistente(id);
        tarea.setTitulo(request.getTitulo().trim());
        tarea.setDescripcion(request.getDescripcion() != null ? request.getDescripcion().trim() : "");

        Tarea actualizada = tareaRepository.guardar(tarea);
        return mapearAResponse(actualizada);
    }

    public TareaResponse actualizarEstadoCompletada(String id, TareaEstadoRequest request) {
        Tarea tarea = buscarTareaExistente(id);
        tarea.setCompletada(Boolean.TRUE.equals(request.getCompletada()));
        Tarea actualizada = tareaRepository.guardar(tarea);
        return mapearAResponse(actualizada);
    }

    public void eliminarTarea(String id) {
        buscarTareaExistente(id);
        tareaRepository.eliminarPorId(id);
    }

    private Tarea buscarTareaExistente(String id) {
        return tareaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontro la tarea con id: " + id));
    }

    private TareaResponse mapearAResponse(Tarea tarea) {
        return new TareaResponse(
                tarea.getId(),
                tarea.getTitulo(),
                tarea.getDescripcion(),
                tarea.isCompletada(),
                tarea.getFechaCreacion(),
                tarea.getHoraCreacion()
        );
    }
}