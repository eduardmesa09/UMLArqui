package com.mycompany.uml_arqui.classes;

import com.mycompany.uml_arqui.classes.absatracts.Profesor;
import com.mycompany.uml_arqui.enums.NivelAcademico;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Curso {

    private String id;
    private String nombre;
    private String descripcion;
    private int creditos;
    private NivelAcademico nivel;
    private int cupo;
    private Profesor profesorAsignado;
    private final List<Curso> prerequisitos;

    public Curso(String id, String nombre, String descripcion, int creditos, NivelAcademico nivel, int cupo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creditos = creditos;
        this.nivel = nivel;
        this.cupo = cupo;
        this.prerequisitos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public NivelAcademico getNivel() {
        return nivel;
    }

    public void setNivel(NivelAcademico nivel) {
        this.nivel = nivel;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public Profesor getProfesorAsignado() {
        return profesorAsignado;
    }

    public List<Curso> getPrerequisitos() {
        return Collections.unmodifiableList(prerequisitos);
    }

    public void agregarPrerequisito(Curso curso) {
        if (curso != null) {
            prerequisitos.add(curso);
        }
    }

    public void asignarProfesor(Profesor profesor) {
        this.profesorAsignado = profesor;
    }

    public String reportes() {
        return String.format("Curso %s - Cupo %d", nombre, cupo);
    }
}
