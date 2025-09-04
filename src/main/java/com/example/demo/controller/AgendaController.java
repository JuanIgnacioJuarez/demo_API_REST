package com.example.demo.controller;

import com.example.demo.Service.AgendaService;
import com.example.demo.model.Agenda;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agenda")
public class AgendaController {

    @Autowired
    private AgendaService agendaService;

    @GetMapping
    public List<Agenda> listarItems() {
        return agendaService.listar();
    }

    @GetMapping("/{id}")
    public Agenda obtenerItemXId(@PathVariable Long id) {
        return agendaService.obtenerItemXId(id);
    }

    @GetMapping("/buscar")
    public List<Agenda> obtenerItemsXNombreApellidoParcial(@RequestParam String texto){
        return agendaService.obtenerItemsXNombreApellidoParcial(texto);
    }

    @PostMapping
    public Agenda insertarItem(@RequestBody Agenda item) {
        return agendaService.insertarItem(item);
    }

    @PutMapping("/{id}")
    public Agenda actualizarItem(@PathVariable Long id, @RequestBody Agenda item) {
        return agendaService.actualizarItem(id, item);
    }

    @DeleteMapping("/{id}")
    public String eliminarItem(@PathVariable Long id) {
        boolean eliminado = agendaService.eliminarItem(id);
        return eliminado ? "Item eliminado" : "Item no encontrado";


    }
}
