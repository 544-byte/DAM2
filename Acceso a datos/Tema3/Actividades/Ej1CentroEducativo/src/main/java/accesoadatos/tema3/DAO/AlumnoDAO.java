package accesoadatos.tema3.DAO;

import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entities.Alumno;
import org.hibernate.SessionFactory;

import java.util.List;

public class AlumnoDAO {
    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void insertar(Alumno alumno){
        sf.inTransaction(s -> s.persist(alumno));
    }

    public Alumno buscarPorId(int id) {
        return sf.fromSession(s -> s.find(Alumno.class, id));
    }

    public List<Alumno> listarTodos () {
        return sf.fromSession(s ->
                s.createQuery("from Alumno", Alumno.class).getResultList()
        );
    }

    public boolean modificar(Alumno alumno) {
        return sf.fromTransaction(s -> {
            if (s.find(Alumno.class, alumno.getIdAlumno()) == null) {
                return false;
            }
            s.merge(alumno);
            return true;
        });
    }

    public boolean borrar(int id) {
        return sf.fromTransaction(s -> {
            Alumno alumno = s.find(Alumno.class, id);
            if (alumno == null) {
                return false;
            }
            s.remove(alumno);
            return true;
        });
    }
}
