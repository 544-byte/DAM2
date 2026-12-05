package accesoadatos.tema3.entities;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "libro")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdLibro")
    private int idLibro;

    @Column(name = "Titulo", nullable = false, length = 100)
    private String titulo;

    @Column(name = "Autor", length = 80)
    private String autor;

    @Column(name = "NumPaginas")
    private Integer numPaginas;

    @Column(name = "Precio", precision=8, scale = 2)
    private BigDecimal precio;

    @Column(name = "Disponible", nullable = false)
    private boolean disponible;

    public Libro() {}

    public Libro(String titulo,String autor, Integer numPaginas, BigDecimal precio, boolean disponible) {
        setTitulo(titulo);
        setAutor(autor);
        setNumPaginas(numPaginas);
        setPrecio(precio);
        setDisponible(disponible);
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(Integer numPaginas) {
        this.numPaginas = numPaginas;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "idLibro=" + idLibro +
                ", titulo='" + titulo +
                ", autor='" + autor +
                ", numPaginas=" + numPaginas +
                ", precio=" + precio +
                ", disponible=" + disponible +
                '}';
    }
}
