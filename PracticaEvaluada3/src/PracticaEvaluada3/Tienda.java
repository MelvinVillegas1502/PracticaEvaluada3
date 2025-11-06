/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PracticaEvaluada3;

/**
 *
 * @author melvi
 */
    
public class Tienda {
    private String[] productos;
    private int[][] ventas;
    private String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};

    public Tienda(int nProductos) {
        productos = new String[nProductos];
        ventas = new int[7][nProductos];
    }

    public void setProducto(int i, String nombre) {
        productos[i] = nombre;
    }

    // Genera valores aleatorios entre 0 y 9
    public void generarVentasRandom() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < productos.length; j++) {
                ventas[i][j] = (int)(Math.random() * 10);
            }
        }
    }

    //  aqui se calcula el total por producto por COLUMNA :) 
    public int[] totalesPorProducto() {
        int[] totales = new int[productos.length];
        for (int j = 0; j < productos.length; j++) {
            int suma = 0;
            for (int i = 0; i < 7; i++) {
                suma += ventas[i][j];
            }
            totales[j] = suma;
        }
        return totales;
    }

    //  aqui se calcula el total por día por FILA :)
    public int[] totalesPorDia() {
        int[] totalDia = new int[7];
        for (int i = 0; i < 7; i++) {
            int suma = 0;
            for (int j = 0; j < productos.length; j++) {
                suma += ventas[i][j];
            }
            totalDia[i] = suma;
        }
        return totalDia;
    }

    // Aqui se busca el indice de mayor valor 
    private int indiceMax(int[] v) {
        int IMax = 0;
        for (int i = 1; i < v.length; i++) {
            if (v[i] > v[IMax]) {
                IMax = i;
            }
        }
        return IMax;
    }

    // Aqui se hace el texto con los resultados finales que se muestran al cliente 
    public String resumen() {
        String resumen = "Total de ventas por producto:\n";
        int[] totProd = totalesPorProducto();

        // Mostrar totalDia por producto
        for (int i = 0; i < productos.length; i++) {
            resumen = resumen + "• " + productos[i] + ": " + totProd[i] + "\n";
        }

        // Aqui se ve cual es el dia con mayor ventas.
        int[] totDia = totalesPorDia();
        int IMaxDia = indiceMax(totDia);
        resumen = resumen + "\nDía con mayores ventas: " + dias[IMaxDia] +
                 " (" + totDia[IMaxDia] + " ventas)\n";

        // Aqui el producto con mas ventas 
        int IMaxProd = indiceMax(totProd);
        resumen = resumen + "Producto más vendido: " + productos[IMaxProd] +
                 " (" + totProd[IMaxProd] + " unidades)\n";

        return resumen;
    }
}


    

