package accesoadatos.tema3;

/*
drop database if exists concesionario;
create database concesionario;
use concesionario;
    drop table if exists revision;
    drop table if exists coche;
    drop table if exists cliente;

    create table cliente (
        IdCliente int auto_increment primary key,
        NIF varchar(255),
        Nombre varchar(255),
        Direccion varchar(255),
        Ciudad varchar(255),
        Telefono int
    );

    create table coche (
        IdCoche int auto_increment primary key,
        Matricula varchar(255) unique,
        Marca varchar(255),
        Modelo varchar(255) unique,
        Color varchar(255),
        PrecioDeVenta int,
        IdCliente int,
        foreign key (IdCliente) references cliente(IdCliente)
    );

    create table revision (
        IdRevision int auto_increment primary key,
        CambioDeFiltro boolean,
        CambioDeAceite boolean,
        CambioDeFrenos boolean,
        Otros varchar(255),
        IdCoche int,
        foreign key (IdCoche) references coche(IdCoche)
    );

	grant all on concesionario.* to alumno;
*/

import accesoadatos.tema3.interfaces.MainInterface;

public class Main {
    public static void main(String[] args) {
        MainInterface.main();
        HibernateUtil.cerrar();
    }
}