package com.mycompany.uml_arqui.enums;

public enum EstadoInscripcion {
    INSCRITO("Inscrito"),
    CURSANDO("Cursando"),
    APROBADO("Aprobado"),
    REPROBADO("Reprobado"),
    RETIRADO("Retirado");

    private final String descripcion;

    EstadoInscripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
