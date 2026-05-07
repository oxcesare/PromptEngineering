package ux.com.edu.prompt.core;

import java.util.ArrayList;
import java.util.List;

public class PromptBuilder {

    private String rol;
    private String instrucciones;
    private String delimitador = "[PROCESO DE PENSAMIENTO]:";
    /**
     * Lista de pares entrada-salida que sirven como demostraciones (exemplars) en la estrategia Few-Shot.
     * Cada {@link Ejemplo} representa un caso concreto que guía al modelo sobre el formato de respuesta esperado.
     */
    private List<Ejemplo> ejemplos = new ArrayList<>();
    private String entradaUsuario;


    public String getDelimitador() {
        return delimitador;
    }

    public void setDelimitador(String delimitador) {
        this.delimitador = delimitador;
    }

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

    public List<Ejemplo> getEjemplos() {
        return ejemplos;
    }

    public void setEjemplos(List<Ejemplo> ejemplos) {
        this.ejemplos = ejemplos;
    }

    /**
     * Método de conveniencia para agregar un par entrada-salida a la lista de ejemplos.
     * @param entrada Consulta de ejemplo que el usuario podría formular.
     * @param salida  Respuesta ideal que el modelo debería producir para dicha consulta.
     */
    public void agregarEjemplo(String entrada, String salida) {
        this.ejemplos.add(new Ejemplo(entrada, salida));
    }

    public String getEntradaUsuario() {
        return entradaUsuario;
    }

    public void setEntradaUsuario(String entradaUsuario) {
        this.entradaUsuario = entradaUsuario;
    }
}
