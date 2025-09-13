/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tarea4.tenperaturas;

/**
 *
 * @author iamjo
 */
public class Tarea4Tenperaturas {
/* Función que calcule la temperatura promedio de una ciudad durante un periodo de tiempo
   la función debe ser capaz de manejar datos de temperaturas de multiples ciudades 
    y semanas*/
    // Promedio por ciudad en todo el período
    
    public static double[] calcularPromedioCiudades(double[][][] temperaturas) {
        int numCiudades = temperaturas.length;
        double[] promedios = new double[numCiudades];

        for (int ciudad = 0; ciudad < numCiudades; ciudad++) {
            double suma = 0;
            int contador = 0;

            for (int semana = 0; semana < temperaturas[ciudad].length; semana++) {
                for (int dia = 0; dia < temperaturas[ciudad][semana].length; dia++) {
                    suma += temperaturas[ciudad][semana][dia];
                    contador++;
                }
            }
            promedios[ciudad] = suma / contador;
        }
        return promedios;
    }

    // Promedio por semana para cada ciudad
    public static double[][] calcularPromedioSemanas(double[][][] temperaturas) {
        int numCiudades = temperaturas.length;
        int numSemanas = temperaturas[0].length;
        double[][] promedios = new double[numCiudades][numSemanas];

        for (int ciudad = 0; ciudad < numCiudades; ciudad++) {
            for (int semana = 0; semana < numSemanas; semana++) {
                double suma = 0;
                for (int dia = 0; dia < temperaturas[ciudad][semana].length; dia++) {
                    suma += temperaturas[ciudad][semana][dia];
                }
                promedios[ciudad][semana] = suma / temperaturas[ciudad][semana].length;
            }
        }
        return promedios;
    }

    // Promedio por día de la semana (ej: promedio de todos los lunes, martes, etc.)
    public static double[][] calcularPromedioDias(double[][][] temperaturas) {
        int numCiudades = temperaturas.length;
        int numDias = temperaturas[0][0].length;
        double[][] promedios = new double[numCiudades][numDias];

        for (int ciudad = 0; ciudad < numCiudades; ciudad++) {
            for (int dia = 0; dia < numDias; dia++) {
                double suma = 0;
                int contador = 0;
                for (int semana = 0; semana < temperaturas[ciudad].length; semana++) {
                    suma += temperaturas[ciudad][semana][dia];
                    contador++;
                }
                promedios[ciudad][dia] = suma / contador;
            }
        }
        return promedios;
    }

    public static void main(String[] args) {
        String[] nombresCiudades = {"Alamor", "Celica", "Machala"};
        String[] nombresDias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

        // Ejemplo: 3 ciudades, 4 semanas, 7 días
        double[][][] datosTemperaturas = {
            {   // Alamor
               {8.3,9.1,7.6,10.2,6.5,9.9,7.4},     // semana 1
                {9.3,15.9,12.7,11.0,9.8,8.4,9.0},  // semana 2
                {10.3,12.3,8.7,14.3,8.6,10.4,8.5}, // semana 3
                {10.4,11.3,9.7,12.2,8.6,10.4,9.5}  // semana 4
            },
            {   // Celica
                 {15.6,9.7,12.1,13.3,8.4,10.1,7.6}, 
                {15.8,11.0,9.3,13.2,13.0,12.4,9.7},
                {11.8,13.0,12.3,10.2,13.0,10.4,9.7},
                {10.8,13.9,6.4,14.3,9.0,12.5,8.3}
            },
            {   // Machala
                {12.5,13.2,14.0,15.1,13.8,14.5,12.9}, 
                {14.0,15.1,13.3,12.1,16.0,14.5,14.0},
                {14.0,15.1,13.3,12.1,16.0,14.5,14.0},
                {13.7,14.2,12.9,15.1,14.5,15.1,13.9}
            }
        };

        // Promedios generales
        double[] promedioCiudades = calcularPromedioCiudades(datosTemperaturas);
        // Promedios por semana
        double[][] promedioSemanas = calcularPromedioSemanas(datosTemperaturas);
        // Promedios por día de la semana
        double[][] promedioDias = calcularPromedioDias(datosTemperaturas);

        // Mostrar resultados
        for (int i = 0; i < nombresCiudades.length; i++) {
            System.out.println("\n--- " + nombresCiudades[i] + " ---");
            System.out.println("Promedio total: " + promedioCiudades[i]);

            // Semanas
            for (int semana = 0; semana < promedioSemanas[i].length; semana++) {
                System.out.println("  Semana " + (semana + 1) + ": " + promedioSemanas[i][semana]);
            }

            // Días
            for (int dia = 0; dia < promedioDias[i].length; dia++) {
                System.out.println("  Promedio de " + nombresDias[dia] + ": " + promedioDias[i][dia]);
            }
        }
    }
}
