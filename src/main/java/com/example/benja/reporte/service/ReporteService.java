package com.example.benja.reporte.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.benja.reporte.model.Reporte;
import com.example.benja.reporte.repository.ReporteRepository;

@Service
public class ReporteService {

    private final ReporteRepository repository;

    public ReporteService(ReporteRepository repository) {
        this.repository = repository;
    }

    public List<Reporte> obtenerTodosLosReportes() {
        return repository.obtenerTodos();
    }

    public List<Reporte> obtenerReportesUrgentes() {
        List<Reporte> todos = repository.obtenerTodos();
        List<Reporte> urgentes = new ArrayList<>();
        for (Reporte reporteActual : todos) {
            if (reporteActual.getPrioridad().equalsIgnoreCase("ALTA")) {
                urgentes.add(reporteActual);
            }
        }
        return urgentes;
    }

    public Reporte buscarReportePorId(long id) {
        return repository.buscarPorId(id);
    }

    public boolean eliminarReporte(long id) {
        return repository.eliminar(id);
    }

    public Reporte actualizarReporte(long id, Reporte datosNuevos) {
        return repository.actualizar(id, datosNuevos);
    }

    public Reporte crearReporte(Reporte nuevoReporte) {
        return repository.guardar(nuevoReporte);
    }
}