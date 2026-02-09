package com.mycompany.uml_arqui.classes;

import java.time.LocalDate;

public class Calificacion {

    private String descripcion;
    private Double valorPorcentual;
    private Double notaObtenida;
    private LocalDate fechaRegistro;

    public Calificacion(String descripcion, Double valorPorcentual, Double notaObtenida) {
        this.descripcion = descripcion;
        this.valorPorcentual = valorPorcentual;
        this.notaObtenida = notaObtenida;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getValorPorcentual() {
        return valorPorcentual;
    }

    public void setValorPorcentual(Double valorPorcentual) {
        this.valorPorcentual = valorPorcentual;
    }

    public Double getNotaObtenida() {
        return notaObtenida;
    }

    public void setNotaObtenida(Double notaObtenida) {
        this.notaObtenida = notaObtenida;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public Double calcularNotaFinal() {
        double porcentaje = valorPorcentual != null ? valorPorcentual : 0.0;
        double nota = notaObtenida != null ? notaObtenida : 0.0;
        return nota * (porcentaje / 100.0);
    }

    public void registrarCalificacion() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDate.now();
        }
    }
}
