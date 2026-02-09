package com.mycompany.uml_arqui.classes;

import com.mycompany.uml_arqui.classes.absatracts.Profesor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Departamento {

    private String codigo;
    private String nombre;
    private int numProfesores;
    private final List<Profesor> profesores;

    public Departamento(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumProfesores() {
        return numProfesores;
    }

    public List<Profesor> getProfesores() {
        return Collections.unmodifiableList(profesores);
    }

    public void agregarProfesor(Profesor profesor) {
        if (profesor != null) {
            profesores.add(profesor);
            numProfesores = profesores.size();
        }
    }
}
