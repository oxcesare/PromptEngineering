package ux.com.edu.prompt.core;

import java.util.ArrayList;
import java.util.List;

public class PromptBuilder {

    private String rol;
    private String instrucciones;
    private List<String> ejemplos = new ArrayList<>();
    private String entradaUsuario;

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getInstrucciones() {
        return instrucciones;
    }

    public void setInstrucciones(String instrucciones) {
        this.instrucciones = instrucciones;
    }

    public List<String> getEjemplos() {
        return ejemplos;
    }

    public void setEjemplos(List<String> ejemplos) {
        this.ejemplos = ejemplos;
    }

    public String getEntradaUsuario() {
        return entradaUsuario;
    }

    public void setEntradaUsuario(String entradaUsuario) {
        this.entradaUsuario = entradaUsuario;
    }
}
