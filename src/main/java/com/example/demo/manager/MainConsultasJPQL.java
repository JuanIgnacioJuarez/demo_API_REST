package com.example.demo.manager;

import com.example.demo.model.Agenda;

import java.util.List;
import java.util.Scanner;

public class MainConsultasJPQL {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        //obtenerItems();
        //obtenerItemXID();
        //obtenerItemXNombreApellidoParcial();
        //insertarItem();
        //actualizarItem();
        //eliminarItem();

    }

    public static void obtenerItems(){
        AgendaManager am = new AgendaManager();
        List<Agenda> items = am.getItems();
        listarItems(items);
    }

    public static void obtenerItemXID(){
        AgendaManager am = new AgendaManager();
        Agenda item = am.getItemXID(4L);
        listarItem(item);
    }

    public static void obtenerItemXNombreApellidoParcial(){
        AgendaManager am = new AgendaManager();
        List<Agenda> items = am.getItemsXNombreApellidoParcial("Juan");
        listarItems(items);
    }

    public static void insertarItem(){
        AgendaManager am = new AgendaManager();
        Agenda item = new Agenda();
        item = am.insertItem(item);
        System.out.println("Se agregó el item: ");
        listarItem(item);
    }

    public static void actualizarItem(){
        AgendaManager am = new AgendaManager();
        Agenda item = new Agenda();
        int id = 0;
        item = am.updateItem(id, item);
        System.out.println("Se modificó el item: ");
        listarItem(item);
    }

    public static void eliminarItem(){
        AgendaManager am = new AgendaManager();
        boolean eliminado = am.deleteItem(3L);
        if (eliminado){
            System.out.println("Item eliminado.");
        }else{
            System.out.println("Item no encontrado.");
        }
    }

    public static void listarItems(List<Agenda> items){
        for (Agenda item : items){
            System.out.println("Nombre: " + item.getNombre() +
                    "\nApellido: " + item.getApellido() +
                    "\nTelefono: " + item.getTelefono() +
                    "\nEmail: " + item.getEmail() +
                    "\nDomicilio: " + item.getDomicilio());
            System.out.println("");
        }
    }

    public static void listarItem(Agenda item){
        System.out.println("Nombre: " + item.getNombre() +
                "\nApellido: " + item.getApellido() +
                "\nTelefono: " + item.getTelefono() +
                "\nEmail: " + item.getEmail() +
                "\nDomicilio: " + item.getDomicilio());
    }
}
