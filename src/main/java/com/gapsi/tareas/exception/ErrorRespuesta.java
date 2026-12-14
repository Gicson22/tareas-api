package com.gapsi.tareas.exception;

import java.util.List;

public class ErrorRespuesta {

    private int estado;
    private String mensaje;
    private String fechaHora;
    private List<String> detalles;

    public ErrorRespuesta(int estado, String mensaje, String fechaHora, List<String> detalles) {
        this.estado = estado;
        this.mensaje = mensaje;
        this.fechaHora = fechaHora;
        this.detalles = detalles;
    }

    public int getEstado() {
        return estado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public List<String> getDetalles() {
        return detalles;
    }
}