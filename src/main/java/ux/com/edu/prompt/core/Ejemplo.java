package ux.com.edu.prompt.core;

/**
 * Representa un par de ejemplo para la estrategia Few-Shot.
 * Cada ejemplo contiene una entrada del usuario y la salida esperada del modelo,
 * lo que permite guiar al modelo con demostraciones concretas.
 */
public class Ejemplo {

    private String entrada;
    private String salida;

    public Ejemplo(String entrada, String salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    public String getEntrada() {
        return entrada;
    }

    public void setEntrada(String entrada) {
        this.entrada = entrada;
    }

    public String getSalida() {
        return salida;
    }

    public void setSalida(String salida) {
        this.salida = salida;
    }
}

