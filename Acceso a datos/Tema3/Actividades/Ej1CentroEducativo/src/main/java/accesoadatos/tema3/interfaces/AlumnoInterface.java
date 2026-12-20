package accesoadatos.tema3.interfaces;

import accesoadatos.tema3.DAO.AlumnoDAO;
import accesoadatos.tema3.entities.Alumno;

import java.util.Scanner;

public class AlumnoInterface {
    private static final AlumnoDAO dao = new AlumnoDAO();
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
                case 0 -> System.out.println("Cerrando alumnos...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    private static void buscar() {
        System.out.print("Id del alumno: ");
        Alumno a = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(a != null ? a : "No existe ningun alumno con ese id");
    }

    private static void borrar() {
        System.out.print("Id del alumno: ");
        boolean ok;
        try {
            ok = dao.borrar(Integer.parseInt(scan.nextLine()));
        } catch (NumberFormatException e) {
            ok = false;
        }
        System.out.println(ok ? "Alumno borrado" : "No existe ningun alumno con ese id");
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

        Alumno a = new Alumno(nombre, apellidos, correo, edad);

        try {
            dao.insertar(a);
            System.out.println(a);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void modificar() {
        System.out.print("Id del alumno: ");
        Alumno a = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(a != null ? a : "No existe ningun alumno con ese id");

        if (a != null) {
            System.out.println("Introduce los nuevos campos, deja vacío para no editarlos");
            String linea;

            System.out.print("Nombre: ");
            linea = scan.nextLine();
            a.setNombre(linea.isBlank() ? a.getNombre() : linea);

            System.out.print("Apellidos: ");
            linea = scan.nextLine();
            a.setApellidos(linea.isBlank() ? a.getApellidos() : linea);

            System.out.print("Correo: ");
            linea = scan.nextLine();
            a.setCorreo(linea.isBlank() ? a.getCorreo() : linea);

            System.out.print("Edad: ");
            linea = scan.nextLine();
            a.setEdad(linea.isBlank() ? a.getEdad() : Integer.parseInt(linea));

            dao.modificar(a);
        }
    }
}