# Shadow (Forge 1.12.2) - Fases 1 y 2

Requisitos: Java 8 (JDK) y el MDK de Forge 1.12.2 (para el gradle wrapper).

1. Descarga el MDK 1.12.2 desde files.minecraftforge.net y descomprímelo.
2. Copia en esa carpeta: `build.gradle` (reemplaza), `src/` y `README.md` de este zip.
3. En la carpeta: `gradlew setupDecompWorkspace` y luego `gradlew build`.
4. El .jar queda en `build/libs/shadow-0.1.0.jar` -> ponlo en la carpeta `mods` (cliente o servidor).

Comandos: /shadow info | bando | poder | monedas | jefe | setspawn | radio
(los de configuración requieren ser admin/OP).
