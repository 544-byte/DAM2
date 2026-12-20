package accesoadatos.tema3.DAO;

import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entitites.Coche;
import jakarta.persistence.*;
import org.hibernate.SessionFactory;

import java.util.List;

public class CocheDAO {
    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void insertar(Coche coche){
        sf.inTransaction(s -> s.persist(coche));
    }

    public Coche buscarPorId(int id) {
        return sf.fromSession(s -> s.find(Coche.class, id));
    }

    public List<Coche> listarTodos () {
        return sf.fromSession(s ->
                s.createQuery("from Coche").getResultList()
        );
    }

    public boolean modificar(Coche coche) {
        return sf.fromTransaction(s -> {
            if (s.find(Coche.class, coche.getIdCoche()) == null) {
                return false;
            }
            s.merge(coche);
            return true;
        });
    }

    public boolean borrar(int id) {
        return sf.fromTransaction(s -> {
            Coche coche = s.find(Coche.class, id);
            if (coche == null) {
                return false;
            }
            s.remove(coche);
            return true;
        });
    }
}
