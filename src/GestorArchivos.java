import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorArchivos {

    private final String ruta = "datos/estudiantes.txt";

    public void guardarEstudiantes(ArrayList<Estudiante> estudiantes) {

        try {
            File carpeta = new File("datos");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            BufferedWriter escritor = new BufferedWriter(
                    new FileWriter(ruta)
            );

            for (Estudiante estudiante : estudiantes) {

                escritor.write(
                        estudiante.getCodigo() + ";" +
                        estudiante.getNombre() + ";" +
                        estudiante.getNotas()[0] + ";" +
                        estudiante.getNotas()[1] + ";" +
                        estudiante.getNotas()[2]
                );

                escritor.newLine();
            }

            escritor.close();

            System.out.println("Estudiantes guardados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al guardar los estudiantes: "
                    + e.getMessage());
        }
    }

    public ArrayList<Estudiante> cargarEstudiantes() {

        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            System.out.println("No existe un archivo anterior. "
                    + "Se iniciara una lista vacia.");
            return estudiantes;
        }

        try {
            BufferedReader lector = new BufferedReader(
                    new FileReader(archivo)
            );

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

                    Estudiante estudiante = new Estudiante(
                            codigo, nombre, notas
                    );

                    estudiantes.add(estudiante);
                }
            }

            lector.close();

            System.out.println("Estudiantes recuperados: "
                    + estudiantes.size());

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error al leer los estudiantes: "
                    + e.getMessage());
        }

        return estudiantes;
    }
}
