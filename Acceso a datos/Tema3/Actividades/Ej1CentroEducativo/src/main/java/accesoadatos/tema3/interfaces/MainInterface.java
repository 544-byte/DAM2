package accesoadatos.tema3.interfaces;


import java.util.Scanner;

public class MainInterface {

    private static final Scanner scan = new Scanner(System.in);

    public static void main() {
        int opcion;
        do {
            System.out.println("\n1.Alumno 2.Asignatura 3.Profesor 0.Salir");
            System.out.print("Opción: ");
            try {
                opcion = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1 -> AlumnoInterface.main();
                case 2 -> AsignaturaInterface.main();
                case 3 -> ProfesorInterface.main();
                case 0 -> System.out.println("Hasta pronto");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }
}