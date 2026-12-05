package accesoadatos.tema3.entities;

import jakarta.persistence.*;

@Entity
@Table(name="asignatura")
public class Asignatura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="IdAsignatura")
    private int idAsignatura;

    @Column(name="Nombre",length = 100,nullable = false)
    private String nombre;

    @Column(name="Curso",length = 20,nullable = false)
    private String curso;

    @Column(name="NumeroTemas", nullable = false)
    private int numeroTemas;

    @Column(name="Creditos", nullable = false)
    private int creditos;

    @ManyToOne
    @JoinColumn(name="IdProfesor")
    private Profesor profesor;

    public Asignatura() {}

    public Asignatura(String nombre, String curso, int numeroTemas, int creditos) {
        setNombre(nombre);
        setCurso(curso);
        setNumeroTemas(numeroTemas);
        setCreditos(creditos);
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getNumeroTemas() {
        return numeroTemas;
    }

    public void setNumeroTemas(int numeroTemas) {
        this.numeroTemas = numeroTemas;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return "Asignatura{" +
                "idAsignatura=" + idAsignatura +
                ", nombre=" + nombre +
                ", curso=" + curso +
                ", numeroTemas=" + numeroTemas +
                ", creditos=" + creditos +
                ", profesor=" + profesor +
                '}';
    }
}