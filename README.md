# PromptEngineering

Proyecto orientado a la construccion automatizada de prompts complejos usando Programacion Orientada a Objetos y patrones de diseno.

## Objetivo

Disenar e implementar un sistema de software que automatice la construccion de prompts complejos, aplicando los patrones **Builder** y **Strategy** para asegurar modularidad, reutilizacion y mantenibilidad.

## Requerimientos de diseno OO (el deber ser)

### A) Patron Builder (`PromptBuilder`)

`PromptBuilder` debe encargarse de construir un prompt paso a paso, separando el proceso de construccion del resultado final.

Responsabilidades recomendadas:
- Definir componentes del prompt: rol, contexto, tarea, restricciones y formato de salida.
- Permitir API fluida por encadenamiento de metodos.
- Validar campos obligatorios antes de generar el resultado.
- Exponer `build()` para obtener el prompt final como `String`.

### B) Interfaz estructural (`PromptStrategy`)

`PromptStrategy` define el contrato para estructurar prompts segun la tecnica de prompting.

Contrato actual:

```java
public interface PromptStrategy {
    String definirEstructuraPrompt(PromptBuilder promptBuilder);
}
```

Estrategias en el proyecto:
- `ZeroShotStrategy`
- `FewShotStrategy`
- `ChainOfThoughtStrategy`

## Estructura base del proyecto

- `src/main/java/ux/com/edu/prompt/core/PromptBuilder.java`
- `src/main/java/ux/com/edu/prompt/strategies/PromptStrategy.java`
- `src/main/java/ux/com/edu/prompt/strategies/ZeroShotStrategy.java`
- `src/main/java/ux/com/edu/prompt/strategies/FewShotStrategy.java`
- `src/main/java/ux/com/edu/prompt/strategies/ChainOfThoughtStrategy.java`

## Flujo de uso propuesto

1. Configurar un `PromptBuilder` con los datos base.
2. Seleccionar una implementacion de `PromptStrategy`.
3. Ejecutar `definirEstructuraPrompt(builder)`.
4. Obtener el prompt final para enviarlo al modelo de IA.

## Compilacion

Requisitos:
- Java 17
- Maven

```zsh
mvn clean compile
```

## Estado actual

El esqueleto de clases esta creado, pero las estrategias aun retornan `""` y falta implementar la logica completa de construccion de prompts.

