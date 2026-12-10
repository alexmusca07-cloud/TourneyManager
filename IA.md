# Uso de IA — TourneyManager

**Autores:** Adrian Deaconu y Alex Daniel

**IA usada:** Google Gemini y ChatGPT

## Qué hemos hecho nosotros
* **Base de datos:** Creación de todas las tablas en SQLite (`equipos`, `jugadores`, `torneos`, `inscripciones` y `catálogos`), sus relaciones y los datos.

* **Aplicación y ventanas:** Programacion en Java Swing de las pantallas, tablas, buscadores, formularios para añadir, editar yborrar, carga y vista previa de logos, cambio entre tema claro y oscuro, y las reglas para no repetir equipos ni superar el limite de plazas en torneos.

* **Empaquetado y pruebas:** Guardar una imagen con `ico`, compilación del jar, generación del `.exe` con `jpackage`, montaje y prueba del instalador en Windows con inno, capturas de pantalla y subida de la Release `v1.0` a GitHub.

## Consultas a la IA
* Dudas sobre cómo meter las librerías dentro del jar en el `build.xml`, el comando de `jpackage` porque no sabiamos como iba, como empezar con el `instalador.iss` y cómo resolver un conflicto al hacer `git pull`.