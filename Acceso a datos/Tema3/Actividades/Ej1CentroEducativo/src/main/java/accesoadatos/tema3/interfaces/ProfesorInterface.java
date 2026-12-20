package accesoadatos.tema3.interfaces;

import accesoadatos.tema3.DAO.ProfesorDAO;
import accesoadatos.tema3.entities.Profesor;

import java.util.Scanner;

public class ProfesorInterface {
    private static final ProfesorDAO dao = new ProfesorDAO();
    private static final Scanner scan = new Scanner(System.in);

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
                case 0 -> System.out.println("Cerrando profesores...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    private static void buscar() {
        System.out.print("Id del profesor: ");
        Profesor p = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(p != null ? p : "No existe ningun profesor con ese id");
    }

    private static void borrar() {
        System.out.print("Id del profesor: ");
        boolean ok;
        try {
            ok = dao.borrar(Integer.parseInt(scan.nextLine()));
        } catch (NumberFormatException e) {
            ok = false;
        }
        System.out.println(ok ? "Profesor borrado" : "No existe ningun profesor con ese id");
    }

    private static void insertar() {
        String nombre;
        String apellidos;
        String correo;
        int edad;

        System.out.print("Nombre: ");
        nombre = scan.nextLine();

        System.out.print("Apellidos: ");
        apellidos = scan.nextLine();

        System.out.print("Correo: ");
        correo = scan.nextLine();

        System.out.print("Edad: ");
        edad = Integer.parseInt(scan.nextLine());

        Profesor p = new Profesor(nombre, apellidos, correo, edad);

        try {
            dao.insertar(p);
            System.out.println(p);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void modificar() {
        System.out.print("Id del profesor: ");
        Profesor p = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(p != null ? p : "No existe ningun profesor con ese id");

        if (p != null) {
            System.out.println("Introduce los nuevos campos, deja vacío para no editarlos");
            String linea;

            System.out.print("Nombre: ");
            linea = scan.nextLine();
            p.setNombre(linea.isBlank() ? p.getNombre() : linea);

            System.out.print("Apellidos: ");
            linea = scan.nextLine();
            p.setApellidos(linea.isBlank() ? p.getApellidos() : linea);

            System.out.print("Correo: ");
            linea = scan.nextLine();
            p.setCorreo(linea.isBlank() ? p.getCorreo() : linea);

            System.out.print("Edad: ");
            linea = scan.nextLine();
            p.setEdad(linea.isBlank() ? p.getEdad() : Integer.parseInt(linea));

            dao.modificar(p);
        }
    }
}