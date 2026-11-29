package accesoadatos.tema3;
import jakarta.persistence.*;
@Entity
@Table(name = "alumno")
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdAlumno")
    private Integer idAlumno;
    @Column(name = "Nombre", nullable = false, length = 50)
    private String nombre;
    @Column(name = "Apellidos", nullable = false, length = 100)
    private String apellidos;
    @Column(name = "Correo", length = 100, unique = true)
    private String correo;
    @Column(name = "Edad", nullable = false)
    private int edad;
    public Alumno() { } // obligatorio para Hibernate
    public Alumno(String nombre, String apellidos, String correo, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.edad = edad;
    }
    public Integer getIdAlumno() { return idAlumno; }
    public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    // ... resto de getters y setters (apellidos, correo, edad)
    @Override
    public String toString() {
        return "Alumno{id=" + idAlumno + ", " + nombre + " " + apellidos
                + ", " + correo + ", " + edad + " años}";
    }
}