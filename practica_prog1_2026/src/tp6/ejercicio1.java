package tp6;
import java.util.Random;

/* CONSIGNA:
Hacer un programa que dada una matriz de enteros de tamaño 5*10 que se encuentra precargada, invierta el orden del contenido por fila.
Este intercambio no se debe realizar de manera explícita, hay que hacer un método que incluya una iteración de intercambio. */


public class ejercicio1 {
    //dimensiones de la matriz:
    public static final int MAXFILAS = 5;
    public static final int MAXCOLUMNAS = 10;
    //valores q puede tomar la matriz: de 1 a 50:
    public static final int MAXVALOR = 50;
    public static final int MINVALOR = 1;

    public static void cargarMatrizRandom(int [][] matEnteros){
        Random r = new Random();
        for (int f = 0; f < MAXFILAS; f++) {
            for (int c = 0; c < MAXCOLUMNAS; c++) {
                matEnteros[f][c] = (r.nextInt(MAXVALOR - MINVALOR +1)+ MINVALOR); // Genera un entero aleatorio entre 0 y 99
            }
        }
    }

        public static void invertirFilas(int[][] matEnteros) {
        for (int f = 0; f < matEnteros.length; f++) {
            int inicio = 0;
            int fin = matEnteros[f].length - 1;
            while (inicio < fin) {
                int temp = matEnteros[f][inicio];
                matEnteros[f][inicio] = matEnteros[f][fin];
                matEnteros[f][fin] = temp;

                inicio++;
                fin--;
            }
        }
    }

    public static void imprimirMatriz(int [][] matEnteros){
        for(int f=0; f<MAXFILAS; f++){
            for(int c=0; c<MAXCOLUMNAS; c++){
                System.out.println("El valor de la posicion en la fila ["+f+"] columna [" +c+"]");
                System.out.println("es de: " + matEnteros[f][c]);
            }
        }
    }
    public static void main(String[]args){
    
        int[][] matEnteros = new int [MAXFILAS][MAXCOLUMNAS];

        cargarMatrizRandom(matEnteros);
        System.out.println("Matriz original:");
        imprimirMatriz(matEnteros);
        
        System.out.println("\n Matriz invertida:");
        invertirFilas(matEnteros);
        imprimirMatriz(matEnteros);
    }
}