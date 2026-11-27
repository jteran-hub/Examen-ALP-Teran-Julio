# ANÁLISIS DEL SISTEMA DE GESTIÓN ACADÉMICA

## 1. Descripción del problema

El proyecto consiste en desarrollar un sistema de gestión académica utilizando el lenguaje de programación Java. El programa permite registrar estudiantes mediante un código y nombre, ingresar tres calificaciones y realizar cálculos para conocer su rendimiento académico.

Además, permite buscar estudiantes, mostrar la información registrada, calcular promedios, identificar las notas máximas y mínimas, determinar si un estudiante está aprobado o reprobado y generar un reporte general.

La información de los estudiantes se almacena en un archivo de texto llamado `estudiantes.txt`, ubicado dentro de la carpeta `datos`, para conservar los registros y recuperarlos cuando se vuelva a ejecutar el programa.

## 2. Análisis de entradas, procesos y salidas

### 2.1. Entradas

| Variable | Tipo de dato | Descripción |
|---|---|---|
| codigo | String | Código de identificación del estudiante. |
| nombre | String | Nombre completo del estudiante. |
| notas | int[] | Arreglo que almacena las tres calificaciones. |
| opcion | int | Opción seleccionada en el menú principal. |

### 2.2. Procesos

- Registrar estudiantes y comprobar que el código no esté repetido.
- Buscar estudiantes mediante su código.
- Calcular el promedio de las tres calificaciones.
- Obtener la nota máxima y la nota mínima.
- Determinar el estado académico del estudiante.
- Contabilizar estudiantes aprobados y reprobados.
- Calcular el promedio general y el porcentaje de aprobados.
- Identificar al estudiante con el promedio más alto y más bajo.
- Mostrar los estudiantes que se encuentran debajo del promedio general.
- Ordenar los estudiantes según su promedio de mayor a menor.
- Guardar y recuperar la información mediante archivos de texto.

### 2.3. Salidas

- Confirmación del registro de estudiantes.
- Información completa de cada estudiante.
- Resultado de la búsqueda por código.
- Promedio individual de cada estudiante.
- Nota máxima y mínima.
- Estado académico: APROBADO o REPROBADO.
- Reporte general del rendimiento académico.
- Lista de estudiantes ordenada por promedio.
- Mensajes de confirmación y errores durante la ejecución.
- Archivo de texto con los registros almacenados.

## 3. Reglas de funcionamiento

1. Cada estudiante debe tener un código único.
2. Cada estudiante debe registrar un nombre y tres calificaciones.
3. El promedio se obtiene sumando las tres notas y dividiendo el resultado para tres.
4. La nota máxima corresponde a la calificación más alta.
5. La nota mínima corresponde a la calificación más baja.
6. Un estudiante obtiene el estado APROBADO cuando su promedio es mayor o igual a 14.
7. Si el promedio es menor a 14, el estado será REPROBADO.
8. Los estudiantes se pueden buscar mediante su código, sin importar el uso de mayúsculas o minúsculas.
9. Los registros deben conservarse en el archivo `datos/estudiantes.txt`.

## 4. Estructura del programa

El sistema está organizado mediante cuatro clases principales:

| Archivo | Función |
|---|---|
| Main.java | Contiene el método principal y permite ejecutar el menú del sistema. |
| Estudiante.java | Almacena los datos del estudiante y realiza los cálculos individuales. |
| GestionAcademica.java | Administra los estudiantes, las búsquedas, los registros y los reportes académicos. |
| GestorArchivos.java | Se encarga de guardar y recuperar los registros desde el archivo de texto. |

## 5. Almacenamiento de información

Los datos se guardan en el archivo `estudiantes.txt`, ubicado dentro de la carpeta `datos`.

Cada estudiante se almacena en una línea, utilizando el siguiente formato:

`codigo;nombre;nota1;nota2;nota3`

Ejemplo:

`EST001;Juan Perez;16;18;15`

De esta manera, el programa puede recuperar los registros almacenados y continuar trabajando con la información existente.

## 6. Resultado esperado

Al ejecutar el programa, el usuario podrá administrar los registros de los estudiantes mediante las opciones del menú principal. El sistema realizará los cálculos académicos automáticamente, mostrará los resultados correspondientes y permitirá conservar la información en un archivo de texto para futuras ejecuciones.
