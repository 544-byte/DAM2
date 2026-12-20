package accesoadatos.tema3.DAO;


import accesoadatos.tema3.HibernateUtil;
import accesoadatos.tema3.entitites.Cliente;
import org.hibernate.SessionFactory;

import java.util.List;

public class ClienteDAO {
    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void insertar(Cliente cliente){
        sf.inTransaction(s -> s.persist(cliente));
    }

    public Cliente buscarPorId(int id) {
        return sf.fromSession(s -> s.find(Cliente.class, id));
    }

    public List<Cliente> listarTodos () {
        return sf.fromSession(s ->
                s.createQuery("from Cliente").getResultList()
        );
    }

    public boolean modificar(Cliente cliente) {
        return sf.fromTransaction(s -> {
            if (s.find(Cliente.class, cliente.getIdCliente()) == null) {
                return false;
            }
            s.merge(cliente);
            return true;
        });
    }

    public boolean borrar(int id) {
        return sf.fromTransaction(s -> {
            Cliente cliente = s.find(Cliente.class, id);
            if (cliente == null) {
                return false;
            }
            s.remove(cliente);
            return true;
        });
    }

}
