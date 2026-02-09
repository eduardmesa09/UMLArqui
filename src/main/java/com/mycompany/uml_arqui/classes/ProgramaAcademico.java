package com.mycompany.uml_arqui.classes;

import com.mycompany.uml_arqui.enums.Modalidad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProgramaAcademico {

    private String codigo;
    private String nombre;
    private String titulo;
    private int duracion;
    private int creditos;
    private Modalidad modalidad;
    private final List<ProgramaCurso> listaCurso;

    public ProgramaAcademico(String codigo, String nombre, String titulo, int duracion, int creditos, Modalidad modalidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.titulo = titulo;
        this.duracion = duracion;
        this.creditos = creditos;
        this.modalidad = modalidad;
        this.listaCurso = new ArrayList<>();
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

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public Modalidad getModalidad() {
        return modalidad;
    }

    public void setModalidad(Modalidad modalidad) {
        this.modalidad = modalidad;
    }

    public List<ProgramaCurso> getListaCurso() {
        return Collections.unmodifiableList(listaCurso);
    }

    public void agregarCurso(ProgramaCurso programaCurso) {
        if (programaCurso != null) {
            listaCurso.add(programaCurso);
        }
    }
}
