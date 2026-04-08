package com.example.benja.reporte.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.benja.reporte.exception.ReporteNotFoundException;
import com.example.benja.reporte.model.Reporte;
import com.example.benja.reporte.service.ReporteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService service;

    public ReporteController(ReporteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Reporte> listarTodos() {
        return service.obtenerTodosLosReportes();
    }

    @GetMapping("/urgentes")
    public List<Reporte> obtenerUrgentes() {
        return service.obtenerReportesUrgentes();
    }

    @GetMapping("/{id}")
    public Reporte buscarPorId(@PathVariable long id) {
        Reporte reporteEncontrado = service.buscarReportePorId(id);
        if (reporteEncontrado == null) {
            throw new ReporteNotFoundException("No existe ningún reporte con el ID: " + id);
        }
        return reporteEncontrado;
    }

    @PostMapping
    public Reporte crear(@Valid @RequestBody Reporte nuevoReporte) {
        return service.crearReporte(nuevoReporte);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable long id) {
        boolean borrado = service.eliminarReporte(id);
        if (!borrado) {

            throw new ReporteNotFoundException("No se puede eliminar. No existe el reporte con ID: " + id);
        }
        return "Reporte eliminado con éxito";
    }

    @PutMapping("/{id}")
    public Reporte actualizar(@PathVariable long id, @Valid @RequestBody Reporte datosNuevos) {
        Reporte reporteActualizado = service.actualizarReporte(id, datosNuevos);
        if (reporteActualizado == null) {

            throw new ReporteNotFoundException("No se puede actualizar. No existe el reporte con ID: " + id);
        }
        return reporteActualizado;
    }
}