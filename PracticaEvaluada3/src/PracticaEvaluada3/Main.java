/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PracticaEvaluada3;
/**
 *
 * @author melvi
 */


import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Aqui se pide la cantidad de productos que se va a registrar.
        int n = Integer.parseInt(
            JOptionPane.showInputDialog("¿Cuántos productos desea registrar?")
        );

        // Aqui guardamos los nombres de los productos 
        Tienda tienda = new Tienda(n);
        for (int i = 0; i < n; i++) {
            String nombre = JOptionPane.showInputDialog("Nombre del producto " + (i + 1) + ":");
            tienda.setProducto(i, nombre);
        }

        // Aqui se generan ventas aleatorias (0-9) y se hacen los calculos y tira el mensaje 
        tienda.generarVentasRandom();
        JOptionPane.showMessageDialog(null, tienda.resumen());
    }
}

    


