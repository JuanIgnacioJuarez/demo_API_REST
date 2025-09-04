package com.example.demo.Service;

import com.example.demo.manager.AgendaManager;
import com.example.demo.model.Agenda;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
@Service
public class AgendaService {
    @Autowired
    AgendaManager am = new AgendaManager();

    public List<Agenda> listar(){
        List<Agenda> items = am.getItems();
        return items;
    }

    public Agenda obtenerItemXId(long id){
        Agenda item = am.getItemXID(id);
        return item;
    }

    public List<Agenda> obtenerItemsXNombreApellidoParcial(String texto){
        List<Agenda> items = am.getItemsXNombreApellidoParcial(texto);
        return items;
    }

    @Transactional
    public Agenda insertarItem(Agenda item){
        return am.insertItem(item);
    }

    @Transactional
    public Agenda actualizarItem(long id, Agenda item){
        return am.updateItem(id, item);
    }

    @Transactional
    public boolean eliminarItem(long id){
        return am.deleteItem(id);
    }

}
