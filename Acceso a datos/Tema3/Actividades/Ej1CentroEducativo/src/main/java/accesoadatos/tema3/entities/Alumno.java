package accesoadatos.tema3.entities;

import jakarta.persistence.*;

@Entity
@Table(name="alumno")
@NamedQuery(name="Alumno.mayoresDeEdad",query = "from Alumno where edad >= 18 order by apellidos")
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="IdAlumno")
    private int idAlumno;

    @Column(name="Nombre",length = 50 ,nullable = false)
    private String nombre;

    @Column(name="Apellidos",length = 100 ,nullable = false)
    private String apellidos;

    @Column(name="Correo",length = 100,unique = true)
    private String correo;

    @Column(name="Edad",nullable = false)
    private int edad;

    public Alumno() {}

    public Alumno(String nombre, String apellidos, String correo, int edad) {
        setNombre(nombre);
        setApellidos(apellidos);
        setCorreo(correo);
        setEdad(edad);
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "idAlumno=" + idAlumno +
                ", nombre=" + nombre +
                ", apellidos='" + apellidos +
                ", correo=" + correo +
                ", edad=" + edad +
                '}';
    }
}