/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;

/**
 *
 * @author MAU PALACIOS
 */
public class Programa1_Busqueda2D {

    public static void main(String[] args) {
        
        int[][] matriz = {
            {5, 12, 8},
            {3, 9, 15},
            {7, 4, 10}
        };
        
        int valorBuscado = 9;
        
        int[] posicion = buscarValor(matriz, valorBuscado);
        
        if (posicion[0] != -1) {
            System.out.println("Valor " + valorBuscado + " encontrado en la posición [" + 
                             posicion[0] + ", " + posicion[1] + "]");
        } else {
            System.out.println("Valor " + valorBuscado + " no encontrado en la matriz");
        }
    }
    
    public static int[] buscarValor(int[][] matriz, int valor) {
        int[] resultado = {-1, -1}; 
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    resultado[0] = i;
                    resultado[1] = j;
                    return resultado;
                }
            }
        }
        
        return resultado;
    }
}