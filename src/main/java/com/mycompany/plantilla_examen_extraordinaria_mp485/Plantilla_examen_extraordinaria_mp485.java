/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.plantilla_examen_extraordinaria_mp485;

/**
 *
 * @author Vicente
 */
import java.util.Arrays;
import java.util.Scanner;

public class Plantilla_examen_extraordinaria_mp485 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int array[] = new int[5];

        System.out.println("------------------------------");
        System.out.println("INTRODUCCION DE VALORES EN EL ARRAY:");
        System.out.println("");
        
        System.out.println("Anade 5 numeros enteros: ");

        for (int i = 0; i < array.length; i++) {
            
            System.out.print("Posicion " + (i + 1) + ": ");
            
            array [i] = sc.nextInt();

        }
        
        System.out.println("------------------------------");
        System.out.println("PARTE 1: SUMA DE LOS NUMEROS:");
        System.out.println("");
        
        int contador = 0;
        int max = 0;
        int min = 1000;
        
        for (int i = 0; i < array.length; i++) {
            
            contador += array [i];
            
            if (array [i] > max){
                
                max = array [i];
                
            }
            
            if (array [i] < min){
                
                min = array [i];
                
            }

        }
        
        System.out.println("La suma de los numeros es de: " + contador);
        
        System.out.println("------------------------------");
        System.out.println("PARTE 2: NUMERO MAXIMO Y MINIMO:");
        System.out.println("");
       
        System.out.println("El numero MAXIMO es de: " + max);
        System.out.println("El numero MINIMO es de: " + min);

        System.out.println("------------------------------");
        System.out.println("PARTE 3: CANTIDAD DE NUMEROS PARES E IMPARES:");
        System.out.println("");
        
        int contadorPar = 0;
        int contadorImpar = 0;
        
        for (int i = 0; i < array.length; i++) {
            
            int calculo = array [i] / 2;
            
            if (array [i] == 1){
                
                contadorImpar++;
                
            }
            
            else {
            
                if (calculo == 0 || calculo == 2 || calculo == 4 || calculo == 6 || calculo == 8 || calculo == 10){
                // Lo he hecho de esta forma por qué no me acuerdo cómo aplicar el "%".
                    contadorPar++;
                }
                else {
                    contadorImpar++;
                }
            
            }
            
        }
        
        System.out.println("Cantidad de numeros PARES: " + contadorPar);
        System.out.println("Cantidad de numeros IMPARES: " + contadorImpar);        
        
    }
    
}
