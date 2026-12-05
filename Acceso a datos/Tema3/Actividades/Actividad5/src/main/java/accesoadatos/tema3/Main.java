package accesoadatos.tema3;

import org.hibernate.Session;

import org.hibernate.Session;

/*
    drop table if exists libro ;
    create table libro (
        IdLibro int auto_increment primary key,
        Titulo varchar(100) not null,
        Autor varchar(80),
        NumPaginas int,
        Precio decimal (8,2) not null,
        Disponible boolean not null
    );
    grant all on libro to alumno;
*/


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