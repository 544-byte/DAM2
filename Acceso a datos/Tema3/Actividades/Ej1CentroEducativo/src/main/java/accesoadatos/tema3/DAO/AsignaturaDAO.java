package accesoadatos.tema3.DAO;

import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entities.Asignatura;
import org.hibernate.SessionFactory;

import java.util.List;

public class AsignaturaDAO {
    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void insertar(Asignatura asignatura){
        sf.inTransaction(s -> s.persist(asignatura));
    }

    public Asignatura buscarPorId(int id) {
        return sf.fromSession(s -> s.find(Asignatura.class, id));
    }

    public List<Asignatura> listarTodos () {
        return sf.fromSession(s ->
                s.createQuery("from Asignatura", Asignatura.class).getResultList()
        );
    }

    public boolean modificar(Asignatura asignatura) {
        return sf.fromTransaction(s -> {
            if (s.find(Asignatura.class, asignatura.getIdAsignatura()) == null) {
                return false;
            }
            s.merge(asignatura);
            return true;
        });
    }

    public boolean borrar(int id) {
        return sf.fromTransaction(s -> {
            Asignatura asignatura = s.find(Asignatura.class, id);
            if (asignatura == null) {
                return false;
            }
            s.remove(asignatura);
            return true;
        });
    }
}
