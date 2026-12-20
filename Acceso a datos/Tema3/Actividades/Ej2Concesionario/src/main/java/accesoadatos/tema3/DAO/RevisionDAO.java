package accesoadatos.tema3.DAO;

import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entitites.Revision;
import jakarta.persistence.*;
import org.hibernate.SessionFactory;

import java.util.List;

public class RevisionDAO {
    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void insertar(Revision revision){
        sf.inTransaction(s -> s.persist(revision));
    }

    public Revision buscarPorId(int id) {
        return sf.fromSession(s -> s.find(Revision.class, id));
    }

    public List<Revision> listarTodos () {
        return sf.fromSession(s ->
                s.createQuery("from revision").getResultList()
        );
    }

    public boolean modificar(Revision revision) {
        return sf.fromTransaction(s -> {
            if (s.find(Revision.class, revision.getIdRevision()) == null) {
                return false;
            }
            s.merge(revision);
            return true;
        });
    }

    public boolean borrar(int id) {
        return sf.fromTransaction(s -> {
            Revision revision = s.find(Revision.class, id);
            if (revision == null) {
                return false;
            }
            s.remove(revision);
            return true;
        });
    }
}
