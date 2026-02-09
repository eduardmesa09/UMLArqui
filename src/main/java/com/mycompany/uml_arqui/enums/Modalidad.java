package com.mycompany.uml_arqui.enums;

public enum Modalidad {
    PRESENCIAL("Presencial"),
    VIRTUAL("Virtual"),
    SEMIPRESENCIAL("Semipresencial");

    private final String descripcion;

    Modalidad(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
