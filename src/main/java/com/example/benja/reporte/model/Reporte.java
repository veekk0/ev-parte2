package com.example.benja.reporte.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Reporte {
    private long id;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    private long userid;

    @NotBlank(message = "La prioridad es obligatoria")
    private String prioridad;

    private LocalDate fecha = LocalDate.now();

}
