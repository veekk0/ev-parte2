package com.example.benja.reporte.exception;

public class ReporteNotFoundException extends RuntimeException {
    public ReporteNotFoundException(String mensaje) {
        super(mensaje);
    }
}