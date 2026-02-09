package com.mycompany.uml_arqui.enums;

public enum NivelAcademico {
    PREGRADO("Pregrado"),
    POSGRADO("Posgrado");

    private final String descripcion;

    NivelAcademico(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
