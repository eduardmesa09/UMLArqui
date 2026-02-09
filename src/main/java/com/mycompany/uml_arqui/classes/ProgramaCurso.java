package com.mycompany.uml_arqui.classes;

public class ProgramaCurso {

    private boolean obligatorio;
    private Curso curso;

    public ProgramaCurso(boolean obligatorio, Curso curso) {
        this.obligatorio = obligatorio;
        this.curso = curso;
    }

    public boolean isObligatorio() {
        return obligatorio;
    }

    public void setObligatorio(boolean obligatorio) {
        this.obligatorio = obligatorio;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}
