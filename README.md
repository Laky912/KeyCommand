# Attack Key

Mod Fabric ligero que ajusta el alcance de interacción con entidades a **3,7 bloques**.

## Compatibilidad

- Minecraft Java **1.21.11**
- Fabric Loader **0.18.4 o superior**
- Java **21 o superior**
- No necesita Fabric API.

## Instalación

1. Instala Fabric Loader para Minecraft 1.21.11.
2. Coloca `attack-key-1.0.0.jar` en la carpeta `.minecraft/mods`.
3. En multijugador, instala el mismo mod también en el servidor.

En un mundo individual, basta con instalarlo en el cliente: el mod se carga también en el servidor integrado.

**Importante:** para que los golpes a más distancia sean aceptados en multijugador, el servidor debe tener Attack Key instalado. Un mod solo de cliente no puede cambiar las comprobaciones que realiza un servidor sin modificar.

## Compilar

Necesitas JDK 21 y Gradle 9.2.1 o superior:

```bash
gradle clean build
```

El JAR se genera en `build/libs/attack-key-1.0.0.jar`.

También hay una GitHub Action que compila el mod automáticamente al actualizar la rama `attack-key`. El JAR se publica como artefacto de la ejecución.
