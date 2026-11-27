public class Estudiante {

    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    public double calcularPromedio() {
        int suma = 0;

        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        return (double) suma / notas.length;
    }

    public int obtenerNotaMaxima() {
        int mayor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
        }

        return mayor;
    }

    public int obtenerNotaMinima() {
        int menor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        return menor;
    }

    public String obtenerEstado() {
        if (calcularPromedio() >= 14) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }

    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota 1: " + notas[0]);
        System.out.println("Nota 2: " + notas[1]);
        System.out.println("Nota 3: " + notas[2]);
        System.out.printf("Promedio: %.2f%n", calcularPromedio());
        System.out.println("Nota maxima: " + obtenerNotaMaxima());
        System.out.println("Nota minima: " + obtenerNotaMinima());
        System.out.println("Estado: " + obtenerEstado());
    }
}
