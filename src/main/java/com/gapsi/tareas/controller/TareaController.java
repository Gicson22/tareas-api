package com.gapsi.tareas.controller;

import com.gapsi.tareas.dto.TareaEstadoRequest;
import com.gapsi.tareas.dto.TareaRequest;
import com.gapsi.tareas.dto.TareaResponse;
import com.gapsi.tareas.service.TareaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public ResponseEntity<List<TareaResponse>> listarTareas() {
        return ResponseEntity.ok(tareaService.listarTareas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TareaResponse> obtenerTareaPorId(@PathVariable String id) {
        return ResponseEntity.ok(tareaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<TareaResponse> crearTarea(@Valid @RequestBody TareaRequest request) {
        TareaResponse creada = tareaService.crearTarea(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PatchMapping("/{id}/completada")
    public ResponseEntity<TareaResponse> actualizarEstadoCompletada(
            @PathVariable String id,
            @Valid @RequestBody TareaEstadoRequest request) {
        return ResponseEntity.ok(tareaService.actualizarEstadoCompletada(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable String id) {
        tareaService.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }
}