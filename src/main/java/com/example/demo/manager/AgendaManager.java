package com.example.demo.manager;

import com.example.demo.model.Agenda;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AgendaManager {

    @PersistenceContext
    private EntityManager em;

    public List<Agenda> getItems(){
        String jpql = "FROM Agenda";
        Query query = em.createQuery(jpql);

        List<Agenda> items = query.getResultList();
        return items;
    }

    public Agenda getItemXID(long id){
        String jpql = "SELECT i FROM Agenda i WHERE i.id = :id";
        Query query = em.createQuery(jpql);
        query.setParameter("id", id);

        Agenda item = (Agenda) query.getSingleResult();
        return item;
    }

    public List<Agenda> getItemsXNombreApellidoParcial(String texto){
        String jpql = "SELECT a FROM Agenda a WHERE a.nombre LIKE :texto OR a.apellido LIKE :texto";
        Query query = em.createQuery(jpql);
        query.setParameter("texto", "%" + texto + "%");

        List<Agenda> items = query.getResultList();
        return items;
    }

    public Agenda insertItem(Agenda item){
        em.persist(item);
        return item;
    }

    public Agenda updateItem(long id, Agenda item){
        Agenda existente = em.find(Agenda.class, id);
        if (existente == null){
            return null;
        }
        existente.setNombre(item.getNombre());
        existente.setApellido(item.getApellido());
        existente.setTelefono(item.getTelefono());
        existente.setEmail(item.getEmail());
        existente.setDomicilio(item.getDomicilio());
        return em.merge(existente);
    }

    public boolean deleteItem(long id) {
        String jpql = "DELETE FROM Agenda a WHERE a.id = :id";
        Query query = em.createQuery(jpql);
        query.setParameter("id", id);

        int filasEliminadas = query.executeUpdate();
        return filasEliminadas > 0;
    }

    public void cerrarEntityManager(){
        em.close();
    }
}
