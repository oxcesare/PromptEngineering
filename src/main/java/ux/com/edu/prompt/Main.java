package ux.com.edu.prompt;

import ux.com.edu.prompt.core.PromptBuilder;
import ux.com.edu.prompt.strategies.ChainOfThoughtStrategy;
import ux.com.edu.prompt.strategies.FewShotStrategy;

public class Main {
    public static void main(String[] args) {

        PromptBuilder builder = new PromptBuilder();

        // 1. Instrucción de Tarea
        builder.setRol("Crítico de Videojuegos Senior");
        builder.setInstrucciones(
            "Analiza consultas sobre títulos específicos y proporciona una recomendación " +
            "basada en el impacto técnico, narrativa y jugabilidad. " +
            "Responde siempre con el nombre del juego, el género y una breve razón de \"Por qué destaca\"."
        );

        // 2. Ejemplos de Demostración (Exemplars) — con delimitadores <ejemplo>
        builder.agregarEjemplo(
            "¿Cuál es el mejor juego de acción de 2024?",
            "Juego: Black Myth: Wukong | Género: Action RPG | " +
            "Por qué destaca: Combina mitología china con un sistema de combate fluido y gráficos de última generación, " +
            "ofreciendo una experiencia visual y narrativa sin precedentes en el género."
        );
        builder.agregarEjemplo(
            "¿Qué juego de aventura recomendarías de 2023?",
            "Juego: The Legend of Zelda: Tears of the Kingdom | Género: Aventura / Mundo Abierto | " +
            "Por qué destaca: Reinventa la exploración con mecánicas de construcción y física emergente, " +
            "manteniendo una narrativa épica que amplía el universo de Hyrule."
        );

        // 3. Entrada del usuario (la consulta real)
        builder.setEntradaUsuario("¿Cuál es el mejor RPG de 2025?");

        // Construir y mostrar el prompt
        FewShotStrategy strategy = new FewShotStrategy();
        String prompt = strategy.definirEstructuraPrompt(builder);
        System.out.println(prompt);


        System.out.println("***************************************************************");

        ChainOfThoughtStrategy chainOfThoughtStrategy = new ChainOfThoughtStrategy();
        builder = new PromptBuilder();
        builder.setRol("Ingeniero en Inteligencia Artificial");
        builder.setInstrucciones("Indentifica las tendencias en modelos LLM locales");
        builder.setDelimitador("Lllam3, Gemm2 son dos modelos que responden de manera correcta en un entorno local");
        builder.setEntradaUsuario("¿Dime cual es el mejor modelo LLM?");
        String prompt2 = chainOfThoughtStrategy.definirEstructuraPrompt(builder);
        System.out.println(prompt2);

    }
}