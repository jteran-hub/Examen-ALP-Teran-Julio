import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        GestionAcademica gestion = new GestionAcademica();
        GestorArchivos archivos = new GestorArchivos();

        archivos.cargarEstudiantes(gestion);

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE GESTION ACADEMICA =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar estudiante");
            System.out.println("3. Listar estudiantes");
            System.out.println("4. Generar reporte academico");
            System.out.println("5. Guardar y salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\nREGISTRAR ESTUDIANTE");

                    System.out.print("Ingrese el codigo: ");
                    String codigo = entrada.nextLine();

                    System.out.print("Ingrese el nombre: ");
                    String nombre = entrada.nextLine();

                    int[] notas = new int[3];

                    for (int i = 0; i < 3; i++) {

                        System.out.print("Ingrese la nota " + (i + 1) + ": ");
                        notas[i] = entrada.nextInt();
                    }

                    entrada.nextLine();

                    Estudiante estudiante =
                            new Estudiante(codigo, nombre, notas);

                    if (gestion.registrarEstudiante(estudiante)) {

                        System.out.println("Estudiante registrado correctamente.");

                        archivos.guardarEstudiantes(gestion);

                    } else {

                        System.out.println("El codigo ya se encuentra registrado.");
                    }

                    break;

                case 2:

                    System.out.print("\nIngrese el codigo del estudiante: ");
                    String buscar = entrada.nextLine();

                    Estudiante encontrado = gestion.buscarEstudiante(buscar);

                    if (encontrado != null) {

                        encontrado.mostrarInformacion();

                    } else {

                        System.out.println("Estudiante no encontrado.");
                    }

                    break;

                case 3:

                    gestion.listarEstudiantes();

                    break;

                case 4:

                    gestion.generarReporte();

                    break;

                case 5:

                    archivos.guardarEstudiantes(gestion);

                    System.out.println("Sistema finalizado.");

                    break;

                default:

                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);

        entrada.close();
    }
}
