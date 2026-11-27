import java.util.ArrayList;
import java.util.Comparator;

public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        estudiantes = new ArrayList<>();
    }

    public boolean registrarEstudiante(Estudiante estudiante) {

        if (buscarEstudiante(estudiante.getCodigo()) != null) {
            return false;
        }

        estudiantes.add(estudiante);
        return true;
    }

    public Estudiante buscarEstudiante(String codigo) {

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getCodigo().equalsIgnoreCase(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    public void listarEstudiantes() {

        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        System.out.println("\nLISTA DE ESTUDIANTES");

        for (Estudiante estudiante : estudiantes) {
            estudiante.mostrarInformacion();
            System.out.println("----------------------------");
        }
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void generarReporte() {

        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes para generar el reporte.");
            return;
        }

        int aprobados = 0;
        int reprobados = 0;
        double sumaPromedios = 0;

        Estudiante mayor = estudiantes.get(0);
        Estudiante menor = estudiantes.get(0);

        for (Estudiante estudiante : estudiantes) {

            double promedio = estudiante.calcularPromedio();

            sumaPromedios += promedio;

            if (estudiante.obtenerEstado().equals("APROBADO")) {
                aprobados++;
            } else {
                reprobados++;
            }

            if (promedio > mayor.calcularPromedio()) {
                mayor = estudiante;
            }

            if (promedio < menor.calcularPromedio()) {
                menor = estudiante;
            }
        }

        double promedioGeneral = sumaPromedios / estudiantes.size();

        double porcentajeAprobados =
                (aprobados * 100.0) / estudiantes.size();

        System.out.println("\n========== REPORTE ACADEMICO ==========");

        System.out.println("Total de estudiantes: " + estudiantes.size());

        System.out.println("Estudiantes aprobados: " + aprobados);

        System.out.println("Estudiantes reprobados: " + reprobados);

        System.out.printf("Promedio general: %.2f%n", promedioGeneral);

        System.out.printf("Porcentaje de aprobados: %.2f%%%n",
                porcentajeAprobados);

        System.out.println("\nEstudiante con promedio mas alto:");
        mayor.mostrarInformacion();

        System.out.println("\nEstudiante con promedio mas bajo:");
        menor.mostrarInformacion();

        System.out.println("\nEstudiantes debajo del promedio general:");

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.calcularPromedio() < promedioGeneral) {
                System.out.println(estudiante.getNombre()
                        + " - Promedio: "
                        + estudiante.calcularPromedio());
            }
        }

        System.out.println("\nLISTADO ORDENADO POR PROMEDIO:");

        ArrayList<Estudiante> ordenados =
                new ArrayList<>(estudiantes);

        ordenados.sort(
                Comparator.comparingDouble(Estudiante::calcularPromedio)
                        .reversed()
        );

        for (Estudiante estudiante : ordenados) {
            estudiante.mostrarInformacion();
            System.out.println("----------------------------");
        }
    }
}

