package accesoadatos.tema3;

import accesoadatos.tema3.entitites.Cliente;
import accesoadatos.tema3.entitites.Coche;
import accesoadatos.tema3.entitites.Revision;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class Transacciones {
    private static SessionFactory sf = HibernateUtil.getSessionFactory();
    static void main() {
        //sf.inTransaction(s -> venderCoche(s,"jfk",2));
        venderVariosCoches(List.of("bbe"),1);
    }

    public static void venderCoche(Session s, String matricula, int codigoCliente) {
            Coche coche = s.createNamedQuery("coche.porMatricula",Coche.class).setParameter("matricula",matricula).getSingleResultOrNull();
            Cliente cliente = s.find(Cliente.class, codigoCliente);
            if (coche == null || cliente == null) {
                throw new IllegalArgumentException("Coche o cliente inexistente");
            }
            if (coche.getPropietario() != null) {
                throw new IllegalStateException("El coche ya está vendido");
            }
            cliente.addCoche(coche);
            Revision entrega = new Revision();
            entrega.setOtros("Revisión de entrega"
          + "Revisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entregaRevisión de entrega"
                    );
            entrega.setCoche(coche);
            coche.getRevisiones().add(entrega);
    }

    public static void venderVariosCoches(List<String> matriculas, int codCli){
        sf.inTransaction(s -> {
            matriculas.forEach(matricula -> {
                venderCoche(s,matricula, codCli);
            });
        });
    }

}
