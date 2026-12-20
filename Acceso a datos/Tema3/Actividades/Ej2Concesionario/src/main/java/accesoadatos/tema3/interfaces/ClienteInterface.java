package accesoadatos.tema3.interfaces;

import accesoadatos.tema3.DAO.ClienteDAO;
import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entitites.Cliente;
import jakarta.persistence.Column;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ClienteInterface {

    private static final ClienteDAO dao = new ClienteDAO();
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
                case 0 -> System.out.println("Cerrando clientes...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }
    private static void buscar() {
        do {
            System.out.print("Id del cliente: ");
            try {
                Cliente c = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
                System.out.println(c != null ? c : "No existe ningún cliente con ese id");
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("Tienes que introducir un número.");
            }
        } while (numberFormatException);
    }
    private static void borrar() {
        System.out.print("Id del cliente: ");
        boolean ok;
        try {
            ok = dao.borrar(Integer.parseInt(scan.nextLine()));
        } catch (NumberFormatException e) {
            ok = false;
        }
        System.out.println(ok ? "Cliente borrado" : "No existe ningún cliente con ese id");
    }

    private static void insertar() {
        String nif;
        String nombre;
        String direccion;
        String ciudad;
        int telefono;

        System.out.print("NIF del cliente: ");
        nif = scan.nextLine();
        System.out.print("Nombre del cliente: ");
        nombre = scan.nextLine();
        System.out.print("Dirección del cliente: ");
        direccion = scan.nextLine();
        System.out.print("Ciudad del cliente: ");
        ciudad = scan.nextLine();
        do {
            System.out.print("Teléfono del cliente: ");
            try {
                telefono = Integer.parseInt(scan.nextLine());
                Cliente c = new Cliente(nif,nombre,direccion,ciudad,telefono);
                numberFormatException = false;
                try {
                    dao.insertar(c);
                    System.out.println(c);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("Tienes que introducir un número.");
            }
        } while (numberFormatException);

    }

    private static void modificar() {
        System.out.print("Id del cliente: ");
        Cliente c = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(c != null ? c : "No existe ningún cliente con ese id");
        if (c != null) {
            System.out.println("Introduce los nuevos campos, deja vacío para no editarlos");
            String linea;
            System.out.print("NIF del cliente: "); linea = scan.nextLine();
            c.setNif(linea.isBlank() ? c.getNif() : linea);
            System.out.print("Nombre del cliente: "); linea = scan.nextLine();
            c.setNombre(linea.isBlank() ? c.getNombre() : linea);
            System.out.print("Dirección del cliente: "); linea = scan.nextLine();
            c.setDireccion(linea.isBlank() ? c.getDireccion() : linea);
            System.out.print("Ciudad del cliente: "); linea = scan.nextLine();
            c.setCiudad(linea.isBlank() ? c.getCiudad() : linea);
            do {
                System.out.print("Teléfono del cliente: "); linea = scan.nextLine();
                try {
                    c.setTelefono(linea.isBlank() ? c.getTelefono() : Integer.parseInt(linea));
                    dao.modificar(c);
                    numberFormatException = false;
                } catch (NumberFormatException e) {
                    numberFormatException = true;
                    System.out.println("Tienes que introducir un número.");
                }
            } while (numberFormatException);
        }
    }


}
