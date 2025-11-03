## Objetivos y Propósito del Proyecto

El propósito de este proyecto es aplicar los principios de la Programación Orientada a Objetos (POO) para desarrollar un sistema que gestione diferentes tipos de contenidos audiovisuales, como películas, series, documentales, podcasts y videojuegos.  

El objetivo principal es demostrar el uso de conceptos como herencia, polimorfismo, encapsulamiento, asociación y composición mediante la implementación de un programa funcional y modular en Java.

---

## Clases y Funcionalidades Añadidas

Durante la ampliación del proyecto se añadieron nuevas clases y métodos que extienden el código base proporcionado por el docente.

| Clase | Descripción |
|-------|--------------|
| `Podcast` | Representa un contenido de tipo podcast con título, duración y tema principal. |
| `VideoJuego` | Representa un videojuego con atributos como género y plataforma. |
| `Actor` | Clase asociada a `Pelicula` y `SerieDeTV`, representa a los actores participantes. |
| `Investigador` | Asociada a `Documental`, representa al investigador principal. |
| `Temporada` | Clase usada en `SerieDeTV` para manejar sus temporadas. |
| `PruebaAudioVisual` | Clase principal con el método `main` que ejecuta y prueba todas las clases. |

Además, se implementaron métodos adicionales para:
- Crear y mostrar detalles de cada tipo de contenido.
- Asociar objetos entre clases (por ejemplo, actores con películas o temporadas con series).
- Aplicar polimorfismo mediante el método `mostrarDetalles()` sobreescrito en cada subclase.

---

## Instrucciones para Clonar y Ejecutar el Proyecto


### Clonar el repositorio
Abre una terminal o consola y ejecuta el siguiente comando:

```bash
git clone https://github.com/Alexlupercio/poo_proyecto_contenidos_audiovisuales.git
```
### Abrir en Eclipse IDE
1. Abre **Eclipse IDE**.  
2. Selecciona **File → Import → Existing Projects into Workspace**.  
3. Busca la carpeta del proyecto que clonaste.  
4. Haz clic en **Finish**.

Haz clic derecho y selecciona Run As → Java Application.

La consola mostrará los resultados de cada tipo de contenido audiovisual creado.

## Mejoras Adicionales Implementadas

- Reestructuración del código para mejorar la legibilidad y la organización del proyecto.  
- Aplicación de buenas prácticas en el uso de encapsulamiento, herencia y polimorfismo.  
- Implementación de relaciones entre clases mediante asociación, agregación y composición.  
- Organización de los paquetes (`poo`, `uni1a`) de acuerdo con la estructura académica.  
- Integración del proyecto con GitHub para control de versiones y respaldo del código.  
- Pruebas funcionales en la clase `PruebaAudiovisual` para verificar el correcto funcionamiento del sistema.

---

## Autor

**Alex Sebastián Lupercio Calderón**  
Estudiante de Ingeniería de Software  
Universidad Politécnica Salesiana  

Noviembre 2025


