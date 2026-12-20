package accesoadatos.tema3;

import accesoadatos.tema3.entities.Alumno;
import accesoadatos.tema3.entities.Asignatura;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Scanner;

public class Consultas {
    static private final SessionFactory sf = HibernateUtil.getSessionFactory();
    static private Scanner scan = new Scanner(System.in);
    static void main() {

        System.out.print("Presiona enter para empezar la consulta 1"); scan.nextLine();
        consulta1().forEach(System.out::println);

        System.out.print("\n\nPresiona enter para empezar la consulta 2"); scan.nextLine();
        System.out.print("Introduce texto a buscar: ");
        consulta2(scan.nextLine()).forEach(System.out::println);

        System.out.print("\n\nPresiona enter para empezar la consulta 3"); scan.nextLine();
        System.out.println(consulta3());

        System.out.print("\n\nPresiona enter para empezar la consulta 4"); scan.nextLine();
        boolean numberFormatException = false;
        do {
            System.out.print("Introduce página a buscar: ");
            try {
                consulta4(Integer.parseInt(scan.nextLine())).forEach(System.out::println);
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("La página tiene que ser un número.");
            }
        } while (numberFormatException);

        System.out.print("\n\nPresiona enter para empezar la consulta 5"); scan.nextLine();
        consulta5().forEach(System.out::println);

        System.out.print("\n\nPresiona enter para empezar la consulta 6"); scan.nextLine();
        System.out.print("Introduce el nombre del curso: ");
        String curso = scan.nextLine();
        do {
            System.out.print("Introduce el numero de temas: ");
            try {
                consulta6(curso,Integer.parseInt(scan.nextLine())).forEach(System.out::println);
                numberFormatException = false;
            } catch (NumberFormatException e) {
                numberFormatException = true;
                System.out.println("NUMERO de temas.\nN U M E R O.");
            }
        } while (numberFormatException);

/*
        Error al crear la SessionFactory: org.hibernate.query.NamedQueryValidationException: Errors in named queries:
            [1] Error in query named 'Alumno.mayoresDeEdad': Could not interpret path expression 'edjad'
            Exception in thread "main" java.lang.ExceptionInInitializerError

        El error salta al crear la session factory
*/
        System.out.print("\n\nPresiona enter para empezar la consulta 7"); scan.nextLine();
        consulta7().forEach(System.out::println);

        HibernateUtil.cerrar();
    }

    static List<Alumno> consulta1(){
        return sf.fromSession(s -> s.createQuery("from Alumno where edad >= 18 order by apellidos", Alumno.class).getResultList());
    }

    static List<Alumno> consulta2(String string){
        return sf.fromSession(s -> s.createQuery("from Alumno where apellidos like :string", Alumno.class).setParameter("string",string+'%').getResultList());
    }

    static double consulta3(){
        try {
            return sf.fromSession(s -> s.createQuery("select avg(a.edad) from Alumno a", Double.class).getSingleResultOrNull());
        } catch (NullPointerException e ){
            System.out.println("No hay Alumnos.");
            return -1;
        }
    }

    static List<Alumno> consulta4(int pagina){
        return sf.fromSession(s -> s.createQuery("from Alumno", Alumno.class).setFirstResult(pagina*5).setMaxResults(5).getResultList());
    }

    static List<Alumno> consulta5(){
        return sf.fromSession(s -> s.createNativeQuery("select * from alumno where Edad >= 18 order by Apellidos", Alumno.class).getResultList());
    }

    static List<Asignatura> consulta6(String curso, int nTemas){
        return sf.fromSession(s -> s.createQuery("from Asignatura where curso = :curso and numeroTemas > :nTemas", Asignatura.class)
                .setParameter("curso",curso)
                .setParameter("nTemas",nTemas)
                .getResultList());
    }

    static List<Alumno> consulta7(){
        return sf.fromSession(s -> s.createNamedQuery("Alumno.mayoresDeEdad", Alumno.class).getResultList());
    }

}
