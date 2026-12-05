package accesoadatos.tema3.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="profesor")
public class Profesor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="IdProfesor")
    private int idProfesor;

    @Column(name="Nombre",length = 100 ,nullable = false)
    private String nombre;

    @Column(name="Apellidos",length = 100 ,nullable = false)
    private String apellidos;

    @Column(name="Correo",length = 100,unique = true)
    private String correo;

    @Column(name="Edad",nullable = false)
    private int edad;

    @OneToMany(mappedBy = "profesor",cascade = CascadeType.ALL)
    private List<Asignatura> asignaturas = new ArrayList<>();

    public Profesor() {}

    public Profesor(String nombre, String apellidos, String correo, int edad) {
        setNombre(nombre);
        setApellidos(apellidos);
        setCorreo(correo);
        setEdad(edad);
    }

    public void addAsignatura(Asignatura asignatura){
        asignaturas.add(asignatura);
        asignatura.setProfesor(this);
    }

    public int getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(int idProfesor) {
        idProfesor = idProfesor;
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
        return "Profesor{" +
                "idProfesor=" + idProfesor +
                ", nombre=" + nombre +
                ", apellidos='" + apellidos +
                ", correo=" + correo +
                ", edad=" + edad +
                '}';
    }
}
