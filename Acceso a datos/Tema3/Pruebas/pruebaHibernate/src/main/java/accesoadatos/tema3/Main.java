package accesoadatos.tema3;

import accesoadatos.tema3.HibernateUtil;
import org.hibernate.Session;

public class Main {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            boolean ok = session.doReturningWork(conexion -> conexion.isValid(2));
            System.out.println("Conexión válida: " + ok);
        } finally {
            HibernateUtil.cerrar();
        }
    }
}