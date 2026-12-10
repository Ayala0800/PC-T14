package tp6;
/*Hacer un programa que dada una matriz de enteros de tamaño 5*10 que se encuentra precargada,
obtenga la cantidad de números pares que tiene y la imprima. */

import java.util.Random;

public class ejercicio2 {
    //dimensiones de la matriz:
    public static final int MAXFILAS = 5;
    public static final int MAXCOLUMNAS = 10;
    //valores q puede tomar la matriz: de 1 a 9:
    public static final int MAXVALOR = 9;
    public static final int MINVALOR = 1;

    public static void cargarMatrizRandom(int [][] matriz){
        Random r = new Random();
        for (int f = 0; f < MAXFILAS; f++) {
            for (int c = 0; c < MAXCOLUMNAS; c++) {
                matriz[f][c] = (r.nextInt(MAXVALOR - MINVALOR +1)+ MINVALOR); // Genera un entero aleatorio entre 0 y 99
            }
        }
    }
    public static void imprimirMatriz(int [][]matriz){
        for(int f=0; f<MAXFILAS; f++){
            for(int c=0; c<MAXCOLUMNAS; c++){
                System.out.print(matriz[f][c]+" ");
            }
            System.out.println(" ");
        }
    }
    public static void contarPares(int [][]matriz){
        int contador = 0;
        for(int f=0; f<MAXFILAS;f++){
            for(int c=0; c<MAXCOLUMNAS;c++){
                if(matriz[f][c]%2==0){
                    contador++;
                }
            }
        }

        System.out.println("\nla cantidad de nros. pares es de: "+ contador);
    }
    public static void main(String[]args){
        //defino matriz
        int [][] matriz = new int [MAXFILAS][MAXCOLUMNAS];

        cargarMatrizRandom(matriz);
        imprimirMatriz(matriz);
        contarPares(matriz);
    }
}