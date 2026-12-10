package tp3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
/*Escribir un diseño de programa que mientras que el usuario
ingrese un número distinto de 0, pida ingresar otro número y lo
imprima. */

public class ejercicio1 {
    public static void main(String[] args) {
        int numero;
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Ingrese un número: ");
         try {
            numero = Integer.valueOf(entrada.readLine());
            while (numero != 0){
                System.out.print("Ingrese otro número (0 para salir): ");
                try {
                    numero = Integer.parseInt(entrada.readLine());
                    imprimirNumero(numero);
                } catch (Exception exc) {
                    System.out.println(exc);
                    numero = 0;
                }
             }
         } catch (Exception exc) {
            System.out.println(exc);
         }
    }
    public static void imprimirNumero(int numero) {
        System.out.println("El número fue: " + numero);
    }
}