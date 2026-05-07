package ux.com.edu.prompt.strategies;

import ux.com.edu.prompt.core.Ejemplo;
import ux.com.edu.prompt.core.PromptBuilder;

public class FewShotStrategy implements PromptStrategy {

    /**
     * Implementación few-showt, donde se incluyen ejemplos específicos para guiar al modelo en la generación de respuestas
     * @param promptBuilder
     * @return
     */
    @Override
    public String definirEstructuraPrompt(PromptBuilder promptBuilder) {

        return "<system>\n" +
                "Eres un experto en el tema: " + promptBuilder.getRol() + "\n" +
                "Instrucciones: " + promptBuilder.getInstrucciones() + "\n" +
                "</system>\n" +
                "<examples>\n" +
                // Aquí se agregarían los ejemplos específicos, por ejemplo:
                construyeEjemplos(promptBuilder) +
                "</examples>\n" +
                "<user>\n" + promptBuilder.getEntradaUsuario() + "\n</user>";
    }

    /**
     * Crear un metodo privado que concatene los ejemplos que envie el usuario en el prompt.
     * Cada {@link Ejemplo} aporta un par entrada-salida real, permitiendo al modelo
     * aprender el patrón de respuesta esperado (few-shot learning).
     */
    public String construyeEjemplos(PromptBuilder promptBuilder) {

        StringBuilder sc = new StringBuilder();
        for (Ejemplo ex : promptBuilder.getEjemplos()) {
            sc.append("<ejemplo>\n")
              .append("Entrada: ").append(ex.getEntrada()).append("\n")
              .append("Salida: ").append(ex.getSalida()).append("\n")
              .append("</ejemplo>\n");
        }
        return sc.toString();
    }
}
