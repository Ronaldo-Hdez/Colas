/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uthh.edd.unidad3.cola;

/**
 *
 * @author Ronaldo
 */
public class main {

    public static void main(String[] args) {
        Cola cola = new Cola();

        System.out.println("¿Vacía? " + cola.isEmpty());

        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);
        System.out.println("Tamaño: " + cola.size());
        System.out.println("Frente (peek): " + cola.peek());

        while (!cola.isEmpty()) {
            System.out.println("dequeue: " + cola.dequeue());
        }

        System.out.println("¿Vacía? " + cola.isEmpty());
    }
}
