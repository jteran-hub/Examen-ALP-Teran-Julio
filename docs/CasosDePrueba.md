# CASOS DE PRUEBA DEL SISTEMA DE GESTIÓN ACADÉMICA

## 1. Objetivo

Comprobar el funcionamiento del sistema de gestión académica mediante diferentes pruebas que permitan verificar el registro, búsqueda, cálculo de promedios, identificación de notas máximas y mínimas, generación de reportes y almacenamiento de estudiantes.

## 2. Casos de prueba

### Caso 1. Registrar un estudiante correctamente

| Elemento | Descripción |
|---|---|
| Entrada | Código: EST001 |
| Nombre | Juan Pérez |
| Notas | 16, 18, 15 |
| Proceso | Registrar al estudiante en el sistema. |
| Resultado esperado | El estudiante se registra correctamente. |
| Estado | Exitoso |

### Caso 2. Registrar un código repetido

| Elemento | Descripción |
|---|---|
| Entrada | Código: EST001 |
| Proceso | Intentar registrar otro estudiante con el mismo código. |
| Resultado esperado | El sistema rechaza el registro porque el código ya existe. |
| Estado | Exitoso |

### Caso 3. Buscar un estudiante existente

| Elemento | Descripción |
|---|---|
| Entrada | Código: EST001 |
| Proceso | Buscar al estudiante registrado. |
| Resultado esperado | El sistema muestra la información de Juan Pérez. |
| Estado | Exitoso |

### Caso 4. Buscar un estudiante inexistente

| Elemento | Descripción |
|---|---|
| Entrada | Código: EST999 |
| Proceso | Buscar un código que no está registrado. |
| Resultado esperado | El sistema indica que no se encontró el estudiante. |
| Estado | Exitoso |

### Caso 5. Calcular el promedio

| Elemento | Descripción |
|---|---|
| Entrada | Notas: 16, 18, 15 |
| Proceso | Sumar las tres calificaciones y dividir para tres. |
| Operación | (16 + 18 + 15) / 3 |
| Resultado esperado | Promedio: 16.33 |
| Estado | Exitoso |

### Caso 6. Obtener la nota máxima y mínima

| Elemento | Descripción |
|---|---|
| Entrada | Notas: 16, 18, 15 |
| Proceso | Comparar las tres calificaciones. |
| Resultado esperado | Nota máxima: 18. Nota mínima: 15. |
| Estado | Exitoso |

### Caso 7. Determinar el estado académico

| Elemento | Descripción |
|---|---|
| Entrada | Notas: 12, 13, 14 |
| Proceso | Calcular el promedio y compararlo con 14. |
| Resultado esperado | Promedio: 13.00. Estado: REPROBADO. |
| Estado | Exitoso |

### Caso 8. Generar el reporte académico

| Elemento | Descripción |
|---|---|
| Entrada | Varios estudiantes registrados. |
| Proceso | Generar el reporte general del sistema. |
| Resultado esperado | Mostrar el total de estudiantes, aprobados, reprobados, promedio general y porcentaje de aprobados. |
| Estado | Exitoso |

### Caso 9. Ordenar estudiantes por promedio

| Elemento | Descripción |
|---|---|
| Entrada | Estudiantes con diferentes promedios. |
| Proceso | Ordenar los registros de mayor a menor promedio. |
| Resultado esperado | Mostrar primero al estudiante con el promedio más alto. |
| Estado | Exitoso |

### Caso 10. Guardar y recuperar estudiantes

| Elemento | Descripción |
|---|---|
| Entrada | Datos de los estudiantes registrados. |
| Proceso | Guardar la información en el archivo estudiantes.txt y volver a ejecutar el programa. |
| Resultado esperado | Los registros se conservan y pueden recuperarse correctamente. |
| Estado | Exitoso |

## 3. Datos utilizados para las pruebas

| Código | Nombre | Nota 1 | Nota 2 | Nota 3 | Promedio | Estado |
|---|---|---:|---:|---:|---:|---|
| EST001 | Juan Calderon | 16 | 18 | 15 | 16.33 | APROBADO |
| EST002 | María López | 12 | 13 | 14 | 13.00 | REPROBADO |
| EST003 | Carlos Perez | 18 | 17 | 19 | 18.00 | APROBADO |

## 4. Resultados esperados del reporte

Con los tres estudiantes registrados, el sistema debe presentar los siguientes resultados:

- Total de estudiantes: 3.
- Estudiantes aprobados: 2.
- Estudiantes reprobados: 1.
- Promedio general: 15.78.
- Porcentaje de aprobados: 66.67%.
- Estudiante con promedio más alto: Carlos Ruiz.
- Estudiante con promedio más bajo: María López.

## 5. Conclusión

Mediante estos casos de prueba se verifica el funcionamiento de las principales opciones del sistema de gestión académica. Las pruebas permiten comprobar que los estudiantes pueden registrarse, buscarse y almacenarse correctamente, además de realizar los cálculos individuales y generar reportes generales sobre su rendimiento académico.
