package com.mycompany.uml_arqui.classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Facultad {

    private String codigo;
    private String nombre;
    private String edificio;
    private int anioFundacion;
    private final List<Departamento> departamentos;
    private final List<ProgramaAcademico> programasAcademicos;

    public Facultad(String codigo, String nombre, String edificio, int anioFundacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edificio = edificio;
        this.anioFundacion = anioFundacion;
        this.departamentos = new ArrayList<>();
        this.programasAcademicos = new ArrayList<>();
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

    public String getEdificio() {
        return edificio;
    }

    public void setEdificio(String edificio) {
        this.edificio = edificio;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public void setAnioFundacion(int anioFundacion) {
        this.anioFundacion = anioFundacion;
    }

    public List<Departamento> getDepartamentos() {
        return Collections.unmodifiableList(departamentos);
    }

    public void agregarDepartamento(Departamento departamento) {
        if (departamento != null) {
            departamentos.add(departamento);
        }
    }

    public List<ProgramaAcademico> getProgramasAcademicos() {
        return Collections.unmodifiableList(programasAcademicos);
    }

    public void agregarProgramaAcademico(ProgramaAcademico programaAcademico) {
        if (programaAcademico != null) {
            programasAcademicos.add(programaAcademico);
        }
    }
}
