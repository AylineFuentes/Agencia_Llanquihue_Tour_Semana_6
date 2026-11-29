# Agencia_Llanquihue_Tour_Semana_6

## Descripción
Proyecto en Java enfocado en el desarrollo orientado a objetos mediante herencia simple, en donde se modelan los distintos servicios turísticos de la agencia a partir de una superclase base y subclases especializadas, aplicando reutilización de atributos con `super(...)` y sobrescritura del método `toString()`.

## Estructura
# `cl.duoc.llanquihuetour.model`
- `ServicioTuristico`: Superclase base con los atributos comunes (`nombre` y `duracionHoras`), getters, setters y `toString()`.
- `RutaGastronomica`: Subclase que hereda de `ServicioTuristico` e incorpora el atributo `numeroDeParadas`.
- `PaseoLacustre`: Subclase que hereda de `ServicioTuristico` e incorpora el atributo `tipoEmbarcacion`.
- `ExcursionCultural`: Subclase que hereda de `ServicioTuristico` e incorpora el atributo `lugarHistorico`.

# `cl.duoc.llanquihuetour.data`
- `GestorServicios`: Clase encargada de instanciar objetos de prueba de cada subclase y desplegar su información.

# `cl.duoc.llanquihuetour.ui`
- `Main`: Ejecución del programa y visualización de los servicios turísticos por consola.

## Instrucciones de uso 
- Abre el proyecto en IntelliJ IDEA y ejecuta la clase `Main`.

## Autor
Ayline Fuentes.
