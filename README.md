# Examen-ALP-Teran-Julio

# SISTEMA DE GESTIÓN ACADÉMICA

## 1. Descripción del proyecto

El proyecto consiste en desarrollar un Sistema de Gestión Académica utilizando el lenguaje de programación Java.

El programa permite registrar estudiantes, almacenar sus datos personales y tres calificaciones, calcular sus promedios y determinar su estado académico.

También permite buscar estudiantes por su código, mostrar sus datos, generar reportes académicos y organizar los registros según el promedio obtenido.

La información se almacena en un archivo de texto llamado `estudiantes.txt`, para conservar los registros y recuperarlos cuando se vuelva a ejecutar el programa.

## 2. Funcionalidades

El sistema cuenta con las siguientes opciones:

- Registrar estudiantes con código, nombre y tres notas.
- Evitar el registro de códigos duplicados.
- Buscar estudiantes mediante su código.
- Mostrar la información de los estudiantes registrados.
- Calcular el promedio individual.
- Obtener la nota máxima y mínima.
- Determinar si el estudiante está aprobado o reprobado.
- Generar un reporte académico general.
- Calcular el porcentaje de estudiantes aprobados.
- Identificar el promedio más alto y más bajo.
- Mostrar estudiantes debajo del promedio general.
- Ordenar estudiantes por promedio de mayor a menor.
- Guardar y recuperar información mediante archivos de texto.

## 3. Tecnologías utilizadas

- **Lenguaje:** Java.
- **Entorno de desarrollo:** Visual Studio Code.
- **Almacenamiento:** Archivos de texto (.txt).
- **Control de versiones:** Git y GitHub.

## 4. Estructura del repositorio

```text
Examen-ALP-Apellido-Nombre/
│
├── README.md
│
├── src/
│   ├── Main.java
│   ├── Estudiante.java
│   ├── GestionAcademica.java
│   └── GestorArchivos.java
│
├── datos/
│   └── estudiantes.txt
│
├── docs/
│   ├── Analisis.md
│   └── CasosDePrueba.md
│
└── evidencias/
    └── Ejecucion.png
```

## 5. Ejecución del programa

Para ejecutar el proyecto se necesita tener instalado Java y un entorno de desarrollo compatible.

1. Descargar o clonar el repositorio.
2. Abrir la carpeta del proyecto en Visual Studio Code.
3. Abrir la carpeta `src`.
4. Ejecutar el archivo `Main.java`.
5. Utilizar las opciones del menú para registrar, buscar y consultar estudiantes.

El archivo `estudiantes.txt` se encuentra dentro de la carpeta `datos` y permite conservar la información registrada.

## 6. Regla de aprobación

El sistema utiliza la siguiente condición:

- Promedio mayor o igual a 14: APROBADO.
- Promedio menor a 14: REPROBADO.

El promedio se calcula sumando las tres calificaciones y dividiendo el resultado para tres.

## 7. Documentación

En la carpeta `docs` se encuentran los siguientes documentos:

- `Analisis.md`: contiene la descripción del problema, entradas, procesos, salidas y reglas del sistema.
- `CasosDePrueba.md`: contiene las pruebas realizadas para comprobar el funcionamiento del programa.

## 8. Evidencias

En la carpeta `evidencias` se incluye una captura de pantalla de la ejecución del programa, mostrando su funcionamiento.

**Asignatura:** Algoritmos y Lógica de Programación.

**Proyecto:** Sistema de Gestión Académica.
