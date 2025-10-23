/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sanchezrosales20251310;

/**
 *
 * @author Verónica
 */

public class Main {
    public static void main(String[] args) {
        // Crear objeto de la lista
        ListaEnlazada lista = new ListaEnlazada();

        // Agregar valores usando punteros (referencias a objetos)
        lista.agregarAlFinal(10);
        lista.agregarAlFinal(20);
        lista.agregarAlFinal(30);
        lista.mostrarLista();

        // Agregar al inicio
        lista.agregarAlInicio(5);
        lista.mostrarLista();

        // Eliminar un valor
        lista.eliminar(20);
        lista.mostrarLista();

        // Eliminar valor no existente
        lista.eliminar(100);
    }
}
