package com.mycompany.uml_arqui.classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Universidad {

    private String nombre;
    private String telefono;
    private String direccion;
    private final List<Facultad> facultades;

    public Universidad(String nombre, String telefono, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.facultades = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Facultad> getFacultades() {
        return Collections.unmodifiableList(facultades);
    }

    public void agregarFacultad(Facultad facultad) {
        if (facultad != null) {
            facultades.add(facultad);
        }
    }
}
