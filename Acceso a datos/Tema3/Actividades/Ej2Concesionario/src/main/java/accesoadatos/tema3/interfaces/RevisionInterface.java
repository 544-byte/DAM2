package accesoadatos.tema3.interfaces;

import accesoadatos.tema3.DAO.CocheDAO;
import accesoadatos.tema3.DAO.RevisionDAO;
import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entitites.Coche;
import accesoadatos.tema3.entitites.Revision;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class RevisionInterface {

    private static final RevisionDAO dao = new RevisionDAO();
    private static final CocheDAO coches = new CocheDAO();
    private static final Scanner scan = new Scanner(System.in);
    private static boolean numberFormatException = false;
    public static void main() {
        int opcion;
        do {
            System.out.println("\n1.Buscar 2.Insertar 3.Modificar 4.Borrar 0.Salir");
            System.out.print("Opción: ");
            try {
                opcion = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> buscar();
                case 2 -> insertar();
                case 3 -> modificar();
                case 4 -> borrar();
                case 0 -> System.out.println("Cerrando revisiones...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }
    private static void buscar() {
        do {
            System.out.print("Id de la revision: ");
            try {
                Revision r = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
                System.out.println(r != null ? r : "No existe ninguna revision con ese id");
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("Tienes que introducir un número.");
            }
        } while (numberFormatException);
    }
    private static void borrar() {
        System.out.print("Id de la revision: ");
        boolean ok;
        try {
            ok = dao.borrar(Integer.parseInt(scan.nextLine()));
        } catch (NumberFormatException e) {
            ok = false;
        }
        System.out.println(ok ? "Revision borrada" : "No existe ninguna revision con ese id");
    }

    private static void insertar() {
        boolean cambioDeFiltro;
        boolean cambioDeAceite;
        boolean cambioDeFrenos;
        String otros;
        Coche coche;

        System.out.println("Selecciona el id del coche revisado: ");
        coches.listarTodos().forEach(System.out::println);
        do {
            try {
                System.out.print("Id del coche: ");
                coche = coches.buscarPorId(Integer.parseInt(scan.nextLine()));
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("Tienes que introducir un número.");
                coche = new Coche();
            }
        } while (numberFormatException);
        System.out.print("¿Se ha cambiado el filtro?");
        try {
            cambioDeFiltro = leerBoolean();
        } catch (Exception e) {
            cambioDeFiltro = false;
        }

        System.out.print("¿Se ha cambiado el aceite?");
        try {
            cambioDeAceite = leerBoolean();
        } catch (Exception e) {
            cambioDeAceite = false;
        }
        System.out.print("¿Se han cambiado los frenos?");
        try {
            cambioDeFrenos = leerBoolean();
        } catch (Exception e) {
            cambioDeFrenos = false;
        }
        System.out.print("Información extendida: ");
        otros = scan.nextLine();

        Revision r = new Revision(cambioDeFiltro,cambioDeAceite,cambioDeFrenos,otros,coche);

        try {
            dao.insertar(r);
            System.out.println(r);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void modificar() {
        System.out.print("Id de la revision: ");
        Revision r = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(r != null ? r : "No existe ninguna revision con ese id");
        if (r != null) {
            System.out.println("Introduce los nuevos campos, deja vacío para no editarlos");
            String linea;
            System.out.print("¿Se ha cambiado el filtro?");
            boolean b;
            try {
                r.setCambioDeFiltro(leerBoolean());
            } catch (Exception e) {
            }

            System.out.print("¿Se ha cambiado el aceite?");
            try {
                r.setCambioDeAceite(leerBoolean());
            } catch (Exception e) {}
            System.out.print("¿Se han cambiado los frenos?");
            try {
                r.setCambioDeFrenos(leerBoolean());
            } catch (Exception e) {}
            System.out.print("Información extendida: "); linea = scan.nextLine();
            r.setOtros(linea.isBlank() ? r.getOtros() : linea);

            dao.modificar(r);
        }
    }

    private static boolean leerBoolean() throws Exception{
        System.out.println("\n1. Si\n2. No");
        String linea = scan.nextLine();
        boolean opt;
        do {
            try {
                switch (Integer.parseInt(linea)){
                    case 1 -> opt = true;
                    case 2 -> opt = false;
                    default -> {
                        System.out.println("1 o 2, no es tan dificil.");
                        opt = leerBoolean();
                    }
                }
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("Tienes que introducir un número.");
                opt = false;
            }
        } while (numberFormatException);
        return opt;
    }
    
}
