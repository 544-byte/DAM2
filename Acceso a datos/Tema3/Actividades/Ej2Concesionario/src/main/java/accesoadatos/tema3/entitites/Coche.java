package accesoadatos.tema3.entitites;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="coche")
@NamedQuery(name="coche.porMatricula", query = "from Coche where matricula = :matricula")
public class Coche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdCoche")
    private int idCoche;

    @Column(name = "Matricula", unique = true)
    private String matricula;

    @Column(name = "Marca")
    private String marca;

    @Column(name = "Modelo")
    private String modelo;

    @Column(name = "Color")
    private String color;

    @Column(name = "PrecioDeVenta")
    private int precioDeVenta;

    @ManyToOne
    @JoinColumn(name = "IdCliente")
    private Cliente propietario;

    @OneToMany(mappedBy = "coche", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Revision> revisiones = new ArrayList<>();

    public Coche() {}

    public Coche(String matricula, String marca, String modelo, String color, int precioDeVenta) {
        setMatricula(matricula);
        setMarca(marca);
        setModelo(modelo);
        setColor(color);
        setPrecioDeVenta(precioDeVenta);
    }

    public void addRevision(Revision revision){
        revisiones.add(revision);
        revision.setCoche(this);
    }

    public int getIdCoche() {
        return idCoche;
    }

    public void setIdCoche(int idCoche) {
        this.idCoche = idCoche;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPrecioDeVenta() {
        return precioDeVenta;
    }

    public void setPrecioDeVenta(int precioDeVenta) {
        this.precioDeVenta = precioDeVenta;
    }

    public Cliente getPropietario() {
        return propietario;
    }

    public void setPropietario(Cliente propietario) {
        this.propietario = propietario;
    }

    public List<Revision> getRevisiones() {
        return revisiones;
    }

    public void setRevisiones(List<Revision> revisiones) {
        this.revisiones = revisiones;
    }

    @Override
    public String toString() {
        return "Coche{" +
                "idCoche=" + idCoche +
                ", matricula=" + matricula +
                ", marca=" + marca +
                ", modelo=" + modelo +
                ", color=" + color +
                ", precioDeVenta=" + precioDeVenta +
                ", propietario=" + (propietario != null ? propietario.getIdCliente() : "null") +
                ", revisiones=" + String.join(",",revisiones.stream().map(revision -> Integer.toString(revision.getIdRevision())).toList()) +
                "]}";
    }
}
