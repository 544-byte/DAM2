package accesoadatos.tema3.interfaces;

import accesoadatos.tema3.DAO.ClienteDAO;
import accesoadatos.tema3.DAO.CocheDAO;
import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entitites.Coche;

import java.util.Scanner;

public class CocheInterface {

    private static final CocheDAO dao = new CocheDAO();
    private static final ClienteDAO clientes = new ClienteDAO();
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
                case 0 -> System.out.println("Cerrando coches...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }
    private static void buscar() {
        do {
            System.out.print("Id del coche: ");
            try {
                Coche c = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
                System.out.println(c != null ? c : "No existe ningún coche con ese id");
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("Tienes que introducir un número.");
            }
        } while (numberFormatException);
    }
    private static void borrar() {
        System.out.print("Id del coche: ");
        boolean ok;
        try {
            ok = dao.borrar(Integer.parseInt(scan.nextLine()));
        } catch (NumberFormatException e) {
            ok = false;
        }
        System.out.println(ok ? "Coche borrado" : "No existe ningún coche con ese id");
    }

    private static void insertar() {
        String matricula;
        String marca;
        String modelo;
        String color;
        int precioDeVenta;

        System.out.print("Matrícula del coche: ");
        matricula = scan.nextLine();
        System.out.print("Marca del coche: ");
        marca = scan.nextLine();
        System.out.print("Modelo del coche: ");
        modelo = scan.nextLine();
        System.out.print("Color del coche: ");
        color = scan.nextLine();
        do {
            System.out.print("Precio de venta del coche: ");
            try {
                precioDeVenta = Integer.parseInt(scan.nextLine());
                Coche c = new Coche(matricula,marca,modelo,color,precioDeVenta);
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
        System.out.print("Id del coche: ");
        Coche c = dao.buscarPorId(Integer.parseInt(scan.nextLine()));
        System.out.println(c != null ? c : "No existe ningún coche con ese id");
        if (c != null) {
            System.out.println("Introduce los nuevos campos, deja vacío para no editarlos");
            String linea;
            System.out.print("Id Cliente: "); linea = scan.nextLine();
            c.setPropietario(linea.isBlank() ? c.getPropietario() : clientes.buscarPorId(Integer.parseInt(linea)));
            System.out.print("Matricula del coche: "); linea = scan.nextLine();
            c.setMatricula(linea.isBlank() ? c.getMatricula() : linea);
            System.out.print("Marca del coche: "); linea = scan.nextLine();
            c.setMarca(linea.isBlank() ? c.getMarca() : linea);
            System.out.print("Modelo del coche: "); linea = scan.nextLine();
            c.setModelo(linea.isBlank() ? c.getModelo() : linea);
            System.out.print("Color del coche: "); linea = scan.nextLine();
            c.setColor(linea.isBlank() ? c.getColor() : linea);
            do {
                System.out.print("Precio de venta del coche: "); linea = scan.nextLine();
                try {
                    c.setPrecioDeVenta(linea.isBlank() ? c.getPrecioDeVenta() : Integer.parseInt(linea));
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
