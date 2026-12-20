package accesoadatos.tema3;

/*
drop database if exists centro_educativo;
create database centro_educativo;
	drop table if exists alumno;
    drop table if exists profesor;
    drop table if exists asignatura;

    create table alumno (
        IdAlumno int auto_increment primary key,
        Nombre varchar(50) not null,
        Apellidos varchar(100) not null,
        Correo varchar(100) unique,
        Edad int not null
    );

    create table profesor (
        IdProfesor int auto_increment primary key,
        Nombre varchar(50) not null,
        Apellidos varchar(100) not null,
        Correo varchar(100) unique,
        Edad int not null
    );

    create table asignatura (
        IdAsignatura int auto_increment primary key,
        Nombre varchar(100) not null,
        Curso varchar(20) not null,
        NumeroTemas int not null,
        Creditos int not null,
        IdProfesor int,
        foreign key (IdProfesor) references profesor(IdProfesor)
    );

    grant all on centro_educativo.* to alumno;
*/

import accesoadatos.tema3.entities.Alumno;
import accesoadatos.tema3.entities.Asignatura;
import accesoadatos.tema3.entities.Profesor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Programa Alumno:");
//        ProgramaAlumno();
//        System.out.println("\n\n\nPrograma Profesor");
//        ProgramaProfesor();
        System.out.println("\n\n\nPrograma Asignatura");
        ProgramaAsignatura();
        HibernateUtil.cerrar();
    }

    private static void ProgramaAlumno(){
        Transaction tx = null;
        try (
                Session session = HibernateUtil.getSessionFactory().openSession();
        ) {
            Scanner scan = new Scanner(System.in);
            Alumno alumno1 = new Alumno("Pedro", "Martínez101", "pedro101@centro.es", 19);
            Alumno alumno2 = new Alumno("María", "Garcia101", "maria101@centro.es", 20);
            Alumno alumno3 = new Alumno("Juan", "López101", "juan101@centro.es", 21);

            System.out.printf("Presiona enter para crear 3 alumnos");
            scan.nextLine();
            System.out.println();
            tx = session.beginTransaction();
            session.persist(alumno1);
            session.persist(alumno2);
            session.persist(alumno3);
            for( Alumno alumno : session.createQuery("from Alumno order by idAlumno",Alumno.class).getResultList()){
                System.out.println(alumno);
            }
            tx.commit();

            System.out.printf("\n\nPresiona enter para leer el alumno1 con su id");
            scan.nextLine();
            tx = session.beginTransaction();
            System.out.println(session.find(Alumno.class,1));
            tx.commit();

            System.out.printf("\n\nPresiona enter para cambiar el correo del segundo por \"correoCambiado101@centro.es\"");
            scan.nextLine();
            tx = session.beginTransaction();
            alumno2.setCorreo("correoCambiado101@centro.es");
            session.merge(alumno2);
            for( Alumno alumno : session.createQuery("from Alumno order by idAlumno",Alumno.class).getResultList()){
                System.out.println(alumno);
            }
            tx.commit();

            System.out.printf("\n\nPresiona enter para eliminar el tercer alumno");
            scan.nextLine();
            tx = session.beginTransaction();
            session.remove(alumno3);
            tx.commit();

            System.out.printf("\n\nPresiona enter para hacer el listado final");
            scan.nextLine();
            tx = session.beginTransaction();
            for( Alumno alumno : session.createQuery("from Alumno order by idAlumno",Alumno.class).getResultList()){
                System.out.println(alumno);
            }
            tx.commit();
        } catch (Exception e){
            if (tx != null && tx.isActive()) tx.rollback();
        }
    }

    private static void ProgramaProfesor(){
        Transaction tx = null;
        try (
                Session session = HibernateUtil.getSessionFactory().openSession();
        ) {
            Scanner scan = new Scanner(System.in);
            Profesor profesor1 = new Profesor("Pedro", "Martínez101", "pedro101@centro.es", 40);
            Profesor profesor2 = new Profesor("María", "Garcia101", "maria101@centro.es", 41);
            Profesor profesor3 = new Profesor("Juan", "López101", "juan101@centro.es", 42);

            System.out.printf("Presiona enter para crear 3 profesores");
            scan.nextLine();
            System.out.println();
            tx = session.beginTransaction();
            session.persist(profesor1);
            session.persist(profesor2);
            session.persist(profesor3);
            for( Profesor profesor : session.createQuery("from Profesor order by idProfesor",Profesor.class).getResultList()){
                System.out.println(profesor);
            }
            tx.commit();

            System.out.printf("\n\nPresiona enter para leer el profesor1 con su id");
            scan.nextLine();
            tx = session.beginTransaction();
            System.out.println(session.find(Profesor.class,1));
            tx.commit();

            System.out.printf("\n\nPresiona enter para cambiar el correo del segundo por \"correoCambiado101@centro.es\"");
            scan.nextLine();
            tx = session.beginTransaction();
            profesor2.setCorreo("correoCambiado101@centro.es");
            session.merge(profesor2);
            for( Profesor profesor : session.createQuery("from Profesor order by idProfesor",Profesor.class).getResultList()){
                System.out.println(profesor);
            }
            tx.commit();

            System.out.printf("\n\nPresiona enter para eliminar el tercer profesor");
            scan.nextLine();
            tx = session.beginTransaction();
            session.remove(profesor3);
            tx.commit();

            System.out.printf("\n\nPresiona enter para hacer el listado final");
            scan.nextLine();
            tx = session.beginTransaction();
            for( Profesor profesor : session.createQuery("from Profesor order by idProfesor",Profesor.class).getResultList()){
                System.out.println(profesor);
            }
            tx.commit();
        } catch (Exception e){
            System.out.println(e);
            if (tx != null && tx.isActive()) tx.rollback();
        }
    }

    private static void ProgramaAsignatura() {
        Transaction tx = null;
        try(
            Session session = HibernateUtil.getSessionFactory().openSession()
        ){
            Scanner scan = new Scanner(System.in);
            Asignatura programacion = new Asignatura("Programación", "1ºDAM", 8, 6);
            Asignatura bbdd = new Asignatura("Bases de datos", "1ºDAM", 8, 6);
            Asignatura lm = new Asignatura("Lenguaje de marca", "1ºDAM", 8, 4);

            System.out.printf("Presiona enter para crear 3 asignaturas");
            scan.nextLine();
            System.out.println();
            tx = session.beginTransaction();
            session.persist(programacion);
            session.persist(bbdd);
            session.persist(lm);
            for( Asignatura asignatura : session.createQuery("from Asignatura order by idAsignatura",Asignatura.class).getResultList()){
                System.out.println(asignatura);
            }
            tx.commit();

            System.out.printf("\n\nPresiona enter para leer la asignatura programación con su id");
            scan.nextLine();
            tx = session.beginTransaction();
            System.out.println(session.find(Asignatura.class,1));
            tx.commit();

            System.out.printf("\n\nPresiona enter para cambiar los creditos de bbdd a 10");
            scan.nextLine();
            tx = session.beginTransaction();
            bbdd.setCreditos(10);
            session.merge(bbdd);
            for( Asignatura asignatura : session.createQuery("from Asignatura order by idAsignatura",Asignatura.class).getResultList()){
                System.out.println(asignatura);
            }
            tx.commit();

            System.out.printf("\n\nPresiona enter para eliminar la tercera asignatura");
            scan.nextLine();
            tx = session.beginTransaction();
            session.remove(lm);
            tx.commit();

            System.out.printf("\n\nPresiona enter para hacer el listado final");
            scan.nextLine();
            tx = session.beginTransaction();
            for( Asignatura asignatura : session.createQuery("from Asignatura order by idAsignatura",Asignatura.class).getResultList()){
                System.out.println(asignatura);
            }
            tx.commit();
        } catch (Exception e){
            if (tx != null && tx.isActive()) tx.rollback();
        }
    }
}

























