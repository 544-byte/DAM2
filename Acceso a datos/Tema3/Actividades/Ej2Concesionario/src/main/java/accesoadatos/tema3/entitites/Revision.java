package accesoadatos.tema3.entitites;

import jakarta.persistence.*;

@Entity
@Table(name = "revision")
public class Revision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdRevision")
    private int idRevision;

    @Column(name = "CambioDeFiltro")
    private boolean cambioDeFiltro;

    @Column(name = "CambioDeAceite")
    private boolean cambioDeAceite;

    @Column(name = "CambioDeFrenos")
    private boolean cambioDeFrenos;

    @Column(name = "Otros")
    private String otros;

    @ManyToOne
    @JoinColumn(name = "IdCoche")
    private Coche coche;

    public Revision() {}

    public Revision(boolean cambioDeFiltro, boolean cambioDeAceite, boolean cambioDeFrenos, String otros, Coche coche) {
        this.cambioDeFiltro = cambioDeFiltro;
        this.cambioDeAceite = cambioDeAceite;
        this.cambioDeFrenos = cambioDeFrenos;
        this.otros = otros;
        this.coche = coche;
    }

    public int getIdRevision() {
        return idRevision;
    }

    public void setIdRevision(int idRevision) {
        this.idRevision = idRevision;
    }

    public boolean isCambioDeFiltro() {
        return cambioDeFiltro;
    }

    public void setCambioDeFiltro(boolean cambioDeFiltro) {
        this.cambioDeFiltro = cambioDeFiltro;
    }

    public boolean isCambioDeAceite() {
        return cambioDeAceite;
    }

    public void setCambioDeAceite(boolean cambioDeAceite) {
        this.cambioDeAceite = cambioDeAceite;
    }

    public boolean isCambioDeFrenos() {
        return cambioDeFrenos;
    }

    public void setCambioDeFrenos(boolean cambioDeFrenos) {
        this.cambioDeFrenos = cambioDeFrenos;
    }

    public String getOtros() {
        return otros;
    }

    public void setOtros(String otros) {
        this.otros = otros;
    }

    public Coche getCoche() {
        return coche;
    }

    public void setCoche(Coche coche) {
        this.coche = coche;
    }

    @Override
    public String toString() {
        return "Revision{" +
                "idRevision=" + idRevision +
                ", cambioDeFiltro=" + cambioDeFiltro +
                ", cambioDeAceite=" + cambioDeAceite +
                ", cambioDeFrenos=" + cambioDeFrenos +
                ", otros=" + otros +
                ", coche=" + coche.getIdCoche() +
                "]}";
    }
}
