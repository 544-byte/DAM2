package accesoadatos.tema3.interfaces;

import java.util.Scanner;

public class MainInterface {

    private static final Scanner scan = new Scanner(System.in);

    public static void main() {
        int opcion;
        do {
            System.out.println("\n1.Cliente 2.Coche 3.Revision 0.Salir");
            System.out.print("Opción: ");
            try {
                opcion = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1 -> ClienteInterface.main();
                case 2 -> CocheInterface.main();
                case 3 -> RevisionInterface.main();
                case 0 -> System.out.println("Hasta pronto");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }
}