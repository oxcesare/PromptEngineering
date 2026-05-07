package ux.com.edu.prompt.strategies;

import ux.com.edu.prompt.core.PromptBuilder;

public class ChainOfThoughtStrategy implements PromptStrategy {

    @Override
    public String definirEstructuraPrompt(PromptBuilder promptBuilder) {
        return """
                Rol: %s
                Instrucciones: %s
                Usa el siguiente formato para tu razonamiento:
                %s
                Entrada: %s
                """.formatted(
                promptBuilder.getRol(),
                promptBuilder.getInstrucciones(),
                promptBuilder.getDelimitador(),
                promptBuilder.getEntradaUsuario()
        );
    }
}
