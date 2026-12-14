package com.gapsi.tareas.dto;

import jakarta.validation.constraints.NotNull;

public class TareaEstadoRequest {

    @NotNull(message = "El estado completada es obligatorio")
    private Boolean completada;

    public Boolean getCompletada() {
        return completada;
    }

    public void setCompletada(Boolean completada) {
        this.completada = completada;
    }
}