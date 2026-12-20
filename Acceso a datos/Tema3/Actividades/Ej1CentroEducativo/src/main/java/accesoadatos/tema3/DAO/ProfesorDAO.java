package accesoadatos.tema3.DAO;

import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entities.Profesor;
import org.hibernate.SessionFactory;

import java.util.List;

public class ProfesorDAO {
    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void insertar(Profesor profesor){
        sf.inTransaction(s -> s.persist(profesor));
    }

    public Profesor buscarPorId(int id) {
        return sf.fromSession(s -> s.find(Profesor.class, id));
    }

    public List<Profesor> listarTodos () {
        return sf.fromSession(s ->
                s.createQuery("from Profesor",Profesor.class).getResultList()
        );
    }

    public boolean modificar(Profesor profesor) {
        return sf.fromTransaction(s -> {
            if (s.find(Profesor.class, profesor.getIdProfesor()) == null) {
                return false;
            }
            s.merge(profesor);
            return true;
        });
    }

    public boolean borrar(int id) {
        return sf.fromTransaction(s -> {
            Profesor profesor = s.find(Profesor.class, id);
            if (profesor == null) {
                return false;
            }
            s.remove(profesor);
            return true;
        });
    }
}
