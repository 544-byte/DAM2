package accesoadatos.tema3;

import accesoadatos.tema3.entitites.Cliente;
import accesoadatos.tema3.entitites.Coche;
import accesoadatos.tema3.entitites.Revision;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Scanner;

public class Consultas {
    static private final SessionFactory sf = HibernateUtil.getSessionFactory();
    static private Scanner scan = new Scanner(System.in);
    static void main() {

        System.out.print("Presiona enter para empezar la consulta 1"); scan.nextLine();
        System.out.print("Introduce NIF del cliente: ");
        consulta1(scan.nextLine()).forEach(System.out::println);

        System.out.print("\n\nPresiona enter para empezar la consulta 2"); scan.nextLine();
        consulta2().forEach(System.out::println);

        System.out.print("\n\nPresiona enter para empezar la consulta 3"); scan.nextLine();
        consulta3().forEach(f -> System.out.println("Cliente: " + f[0] + " | Coches: " + f[1]));

        System.out.print("\n\nPresiona enter para empezar la consulta 4"); scan.nextLine();
        boolean numberFormatException = false;
        do {
            System.out.print("Introduce id del coche: ");
            try {
                consulta4(Integer.parseInt(scan.nextLine())).forEach(System.out::println);
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("El id tiene que ser un número.");
            }
        } while (numberFormatException);

        System.out.print("\n\nPresiona enter para empezar la consulta 5"); scan.nextLine();
        System.out.print("Introduce marca del vehículo: ");
        consulta5(scan.nextLine()).forEach(f -> System.out.println(f[0] + " | " + f[1] + "," + f[2] ));

        System.out.print("\n\nPresiona enter para empezar la consulta 6"); scan.nextLine();
        consulta6().forEach(f -> System.out.println("Cliente: " + f[0] + " | Importe total: " + f[1]));

/*
        Exception in thread "main" org.hibernate.LazyInitializationException: Cannot lazily initialize collection of role 'accesoadatos.tema3.entitites.Cliente.coches' with key '1' (no session)

        El error salta porque no puede inicializarlos ya que apra ello necesita hacer el fetch
*/
        System.out.print("\n\nPresiona enter para empezar la consulta 7"); scan.nextLine();
        do {
            System.out.print("Introduce id del coche: ");
            try {
                consulta7(Integer.parseInt(scan.nextLine())).forEach(System.out::println);
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("El id tiene que ser un número.");
            }
        } while (numberFormatException);

        HibernateUtil.cerrar();
    }

    static List<Coche> consulta1(String nif){
        return sf.fromSession(s -> s.createQuery("from Coche where propietario.nif = :nif", Coche.class).setParameter("nif",nif).getResultList());
    }

    static List<Coche> consulta2(){
        return sf.fromSession(s -> s.createQuery("from Coche where propietario is null", Coche.class).getResultList());
    }

    static List<Object[]> consulta3(){
        return sf.fromSession(s -> s.createQuery("select c.idCliente, count(coches) from Cliente c join c.coches coches group by c.idCliente",Object[].class).getResultList()
        );
    }

    static List<Revision> consulta4(int id){
        return sf.fromSession(s -> s.createQuery("from Revision where coche.idCoche = :id and cambioDeFrenos = true", Revision.class).setParameter("id",id).getResultList());
    }

    static List<Object[]> consulta5(String marca){
        return sf.fromSession(s -> s.createQuery("select r, c.matricula, c.modelo from Revision r join r.coche c where c.marca = :marca and r.cambioDeFrenos = true", Object[].class).setParameter("marca", marca).getResultList());
    }

    static List<Object[]> consulta6(){
        return sf.fromSession(s -> s.createQuery("select c.propietario, sum(c.precioDeVenta) from Coche c where c.propietario is not null group by c.propietario order by sum(c.precioDeVenta) desc", Object[].class).getResultList());
    }

    static List<Cliente> consulta7(int idCliente){
        return sf.fromSession(s -> s.createQuery("select cl from Cliente cl join " + /*fetch*/ "  cl.coches where cl.idCliente = :id",Cliente.class).setParameter("id",idCliente).getResultList());
    }

}
