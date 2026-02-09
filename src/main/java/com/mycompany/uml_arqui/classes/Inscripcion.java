package com.mycompany.uml_arqui.classes;

import com.mycompany.uml_arqui.enums.EstadoInscripcion;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inscripcion {

    private String semestre;
    private LocalDate fechaInscripcion;
    private EstadoInscripcion estado;
    private Estudiante estudiante;
    private Curso curso;
    private final List<Calificacion> calificaciones;

    public Inscripcion(String semestre, Curso curso) {
        this.semestre = semestre;
        this.curso = curso;
        this.fechaInscripcion = LocalDate.now();
        this.estado = EstadoInscripcion.INSCRITO;
        this.calificaciones = new ArrayList<>();
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public EstadoInscripcion getEstado() {
        return estado;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Curso getCurso() {
        return curso;
    }

    public List<Calificacion> getCalificaciones() {
        return Collections.unmodifiableList(calificaciones);
    }

    public void actualizarEstado(EstadoInscripcion nuevoEstado) {
        if (nuevoEstado != null) {
            estado = nuevoEstado;
        }
    }

    public void inscribirseEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
        if (fechaInscripcion == null) {
            fechaInscripcion = LocalDate.now();
        }
    }

    public void agregarCalificacion(Calificacion calificacion) {
        if (calificacion != null) {
            calificaciones.add(calificacion);
        }
    }
}
