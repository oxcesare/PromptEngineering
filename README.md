# PromptEngineering

Proyecto academico para disenar y construir prompts complejos de forma automatizada usando Programacion Orientada a Objetos y patrones de diseno.

## Objetivo

Disenar e implementar un sistema de software que automatice la construccion de prompts complejos, aplicando los patrones Builder y Strategy para garantizar modularidad, reutilizacion y mantenibilidad.

## Requerimientos de diseno OO (deber ser)

### A. Patron Builder (`PromptBuilder`)

`PromptBuilder` debe encapsular la construccion progresiva de un prompt, separando el proceso de armado del resultado final.

Responsabilidades sugeridas:
- Definir los bloques del prompt (rol, contexto, tarea, restricciones, formato de salida).
- Permitir encadenamiento fluido de metodos (`builder style`).
- Validar partes obligatorias antes de construir.
- Exponer un metodo `build()` que retorne el prompt final en `String`.

Ejemplo conceptual:

```java
String prompt = new PromptBuilder()
        .conRol("Eres un tutor de programacion")
        .conContexto("Estudiante de primer semestre")
        .conTarea("Explica que es una interfaz en Java")
        .conRestricciones("Maximo 120 palabras")
        .conFormatoSalida("Lista de 3 puntos")
        .build();
```

### B. Interfaz estructural (`PromptStrategy`)

La interfaz `PromptStrategy` define el contrato para generar la estructura del prompt segun una tecnica de prompting.

Contrato actual en el proyecto:

```java
public interface PromptStrategy {
    String definirEstructuraPrompt(PromptBuilder promptBuilder);
}
```

Implementaciones detectadas:
- `ZeroShotStrategy`
- `FewShotStrategy`
- `ChainOfThoughtStrategy`

Cada estrategia debe:
- Recibir un `PromptBuilder`.
- Configurar la estructura adecuada para su enfoque.
- Retornar el prompt final o una representacion estructurada util.

## Arquitectura base del proyecto

Estructura actual relevante:

- `src/main/java/ux/com/edu/prompt/core/PromptBuilder.java`
- `src/main/java/ux/com/edu/prompt/strategies/PromptStrategy.java`
- `src/main/java/ux/com/edu/prompt/strategies/ZeroShotStrategy.java`
- `src/main/java/ux/com/edu/prompt/strategies/FewShotStrategy.java`
- `src/main/java/ux/com/edu/prompt/strategies/ChainOfThoughtStrategy.java`

## Flujo recomendado

1. Crear y poblar un `PromptBuilder` con datos base.
2. Seleccionar una implementacion de `PromptStrategy`.
3. Ejecutar `definirEstructuraPrompt(builder)`.
4. Obtener el prompt final para enviarlo al modelo de IA.

## Estado actual

El proyecto contiene la estructura inicial de clases e interfaz para Builder + Strategy.
Las implementaciones de estrategias aun retornan `""`, por lo que falta completar la logica de construccion de prompts.

## Como compilar y ejecutar

Requisitos:
- Java 17
- Maven

Compilar:

```zsh
mvn clean compile
```

Ejecutar clase principal actual:

```zsh
java -cp target/classes ux.com.edu.prompt.Main
```

Tambien puedes ejecutar `ux.com.edu.prompt.Main` directamente desde IntelliJ IDEA.

Nota: `Main` aun es un ejemplo base y no integra todavia las estrategias de prompting.

## Proximos pasos sugeridos

- Implementar metodos encadenables en `PromptBuilder`.
- Completar cada estrategia con reglas reales de armado de prompt.
- Crear pruebas unitarias para validar salida por estrategia.
- Integrar un contexto de ejecucion (por ejemplo, `PromptEngine`) que seleccione estrategia en tiempo de ejecucion.

