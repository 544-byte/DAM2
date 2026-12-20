package accesoadatos.tema3.interfaces;

import accesoadatos.tema3.DAO.AsignaturaDAO;
import accesoadatos.tema3.DAO.ProfesorDAO;
import accesoadatos.tema3.entities.Asignatura;
import accesoadatos.tema3.entities.Profesor;

import java.util.Scanner;

public class AsignaturaInterface {
    private static final AsignaturaDAO dao = new AsignaturaDAO();
    private static final ProfesorDAO profesores = new ProfesorDAO();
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
                case 0 -> System.out.println("Cerrando asignaturas...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    private static void buscar() {
        System.out.print("Id de la asignatura: ");
        Asignatura a = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(a != null ? a : "No existe ninguna asignatura con ese id");
    }

    private static void borrar() {
        System.out.print("Id de la asignatura: ");
        boolean ok;
        try {
            ok = dao.borrar(Integer.parseInt(scan.nextLine()));
        } catch (NumberFormatException e) {
            ok = false;
        }
        System.out.println(ok ? "Asignatura borrada" : "No existe ninguna asignatura con ese id");
    }

    private static void insertar() {
        String nombre;
        String curso;
        int numeroTemas;
        int creditos;
        Profesor profesor;

        System.out.print("Nombre: ");
        nombre = scan.nextLine();

        System.out.print("Curso: ");
        curso = scan.nextLine();

        System.out.print("Número de temas: ");
        numeroTemas = Integer.parseInt(scan.nextLine());

        System.out.print("Créditos: ");
        creditos = Integer.parseInt(scan.nextLine());

        System.out.println("Selecciona el id del profesor: ");
        profesores.listarTodos().forEach(System.out::println);
        System.out.print("Id del profesor: ");
        profesor = profesores.buscarPorId(Integer.parseInt(scan.nextLine()));

        Asignatura a = new Asignatura(nombre, curso, numeroTemas, creditos);
        a.setProfesor(profesor);

        try {
            dao.insertar(a);
            System.out.println(a);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void modificar() {
        System.out.print("Id de la asignatura: ");
        Asignatura a = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(a != null ? a : "No existe ninguna asignatura con ese id");

        if (a != null) {
            System.out.println("Introduce los nuevos campos, deja vacío para no editarlos");
            String linea;

            System.out.print("Nombre: ");
            linea = scan.nextLine();
            a.setNombre(linea.isBlank() ? a.getNombre() : linea);

            System.out.print("Curso: ");
            linea = scan.nextLine();
            a.setCurso(linea.isBlank() ? a.getCurso() : linea);

            System.out.print("Número de temas: ");
            linea = scan.nextLine();
            a.setNumeroTemas(linea.isBlank() ? a.getNumeroTemas() : Integer.parseInt(linea));

            System.out.print("Créditos: ");
            linea = scan.nextLine();
            a.setCreditos(linea.isBlank() ? a.getCreditos() : Integer.parseInt(linea));

            System.out.println("Selecciona el id del profesor");
            profesores.listarTodos().forEach(System.out::println);
            System.out.print("Id del profesor: ");
            linea = scan.nextLine();

            if (!linea.isBlank()) {
                Profesor profesor = profesores.buscarPorId(Integer.parseInt(linea));
                a.setProfesor(profesor);
            }

            dao.modificar(a);
        }
    }
}