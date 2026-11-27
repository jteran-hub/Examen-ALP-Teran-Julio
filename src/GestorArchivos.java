import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GestorArchivos {

    private final String archivo = "estudiantes.txt";

    public void guardarEstudiantes(GestionAcademica gestion) {

        try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(archivo))) {

            for (Estudiante estudiante : gestion.getEstudiantes()) {

                escritor.write(
                    estudiante.getCodigo() + ";" +
                    estudiante.getNombre() + ";" +
                    estudiante.getNotas()[0] + ";" +
                    estudiante.getNotas()[1] + ";" +
                    estudiante.getNotas()[2]
                );

                escritor.newLine();
            }

            System.out.println("Datos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public void cargarEstudiantes(GestionAcademica gestion) {

        try (BufferedReader lector =
                new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                String[] datos = linea.split(";");

                if (datos.length == 5) {

                    String codigo = datos[0];
                    String nombre = datos[1];

                    int[] notas = new int[3];

                    notas[0] = Integer.parseInt(datos[2]);
                    notas[1] = Integer.parseInt(datos[3]);
                    notas[2] = Integer.parseInt(datos[4]);

                    Estudiante estudiante =
                            new Estudiante(codigo, nombre, notas);

                    gestion.registrarEstudiante(estudiante);
                }
            }

            System.out.println("Estudiantes cargados correctamente.");

        } catch (IOException e) {
            System.out.println("No existe el archivo anterior. Se creara al guardar.");
        } catch (NumberFormatException e) {
            System.out.println("Error en los datos del archivo.");
        }
    }
}
