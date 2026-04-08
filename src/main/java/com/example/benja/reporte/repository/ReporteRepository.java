package com.example.benja.reporte.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.benja.reporte.model.Reporte;

@Repository
public class ReporteRepository {

    private List<Reporte> listaReportes = new ArrayList<>();

    public ReporteRepository() {
        listaReportes.add(new Reporte(1L, "El PC no enciende", "Abierto", 1001L, "ALTA", LocalDate.now()));
        listaReportes.add(new Reporte(2L, "El teclado no responde", "En Revisión", 1002L, "MEDIA", LocalDate.now()));
    }

    public List<Reporte> obtenerTodos() {
        return listaReportes;
    }

    public Reporte buscarPorId(long idBuscado) {
        for (Reporte reporteActual : listaReportes) {
            if (reporteActual.getId() == idBuscado) {
                return reporteActual;
            }
        }
        return null;
    }

    public boolean eliminar(long idBuscado) {
        Reporte reporteAEliminar = buscarPorId(idBuscado);
        if (reporteAEliminar != null) {
            listaReportes.remove(reporteAEliminar);
            return true;
        }
        return false;
    }

    public Reporte actualizar(long idBuscado, Reporte datosNuevos) {
        Reporte reporteExistente = buscarPorId(idBuscado);

        if (reporteExistente != null) {
            reporteExistente.setDescripcion(datosNuevos.getDescripcion());
            reporteExistente.setEstado(datosNuevos.getEstado());
            reporteExistente.setPrioridad(datosNuevos.getPrioridad());
            return reporteExistente;
        }
        return null;
    }

    public Reporte guardar(Reporte nuevoReporte) {
        listaReportes.add(nuevoReporte);
        return nuevoReporte;
    }
}