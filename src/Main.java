import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        GestionAcademica gestion = new GestionAcademica();
        GestorArchivos archivos = new GestorArchivos();

        archivos.cargarEstudiantes(gestion);

        int opcion;

        do {

            System.out.println("\n==================================");
            System.out.println("       SISTEMA AULALOGIC");
            System.out.println("==================================");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar estudiante");
            System.out.println("3. Listar estudiantes");
            System.out.println("4. Generar reporte academico");
            System.out.println("5. Guardar estudiantes");
            System.out.println("6. Salir");
            System.out.println("==================================");
            System.out.print("Seleccione una opcion: ");

            while (!entrada.hasNextInt()) {
                System.out.println("Ingrese un numero valido.");
                entrada.nextLine();
                System.out.print("Seleccione una opcion: ");
            }

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\nREGISTRO DE ESTUDIANTE");

                    System.out.print("Ingrese codigo: ");
                    String codigo = entrada.nextLine();

                    System.out.print("Ingrese nombre: ");
                    String nombre = entrada.nextLine();

                    int[] notas = new int[3];

                    for (int i = 0; i < notas.length; i++) {

                        System.out.print("Ingrese nota " + (i + 1) + ": ");

                        while (!entrada.hasNextInt()) {
                            System.out.println("Ingrese una nota valida.");
                            entrada.nextLine();
                            System.out.print("Ingrese nota " + (i + 1) + ": ");
                        }

                        notas[i] = entrada.nextInt();
                        entrada.nextLine();
                    }

                    Estudiante estudiante =
                            new Estudiante(codigo, nombre, notas);

                    if (gestion.registrarEstudiante(estudiante)) {

                        System.out.println("Estudiante registrado correctamente.");

                        archivos.guardarEstudiantes(
                                gestion.getEstudiantes()
                        );

                    } else {

                        System.out.println("El codigo ya esta registrado.");

                    }

                    break;

                case 2:

                    System.out.println("\nBUSCAR ESTUDIANTE");

                    System.out.print("Ingrese el codigo: ");
                    String codigoBuscar = entrada.nextLine();

                    Estudiante encontrado =
                            gestion.buscarEstudiante(codigoBuscar);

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

                    archivos.guardarEstudiantes(
                            gestion.getEstudiantes()
                    );

                    break;

                case 6:

                    archivos.guardarEstudiantes(
                            gestion.getEstudiantes()
                    );

                    System.out.println("Gracias por utilizar AulaLogic.");

                    break;

                default:

                    System.out.println("Opcion incorrecta.");

                    break;
            }

        } while (opcion != 6);

        entrada.close();
    }
}
