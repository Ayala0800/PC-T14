package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;
/*Pedir por consola el ingreso de números enteros. Cuando se
ingrese un 0 se debe terminar el programa informando el
promedio de los números ingresados, cuál fue el mayor número y
cuál fue el menor número. */

public class ejercicio15 {
    public static void main (String[] args){
        int numero;
        int suma = 0;
        int mayor = 0;
        int menor = 0;
        int contador = 1;
        float promedio = 0;
        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un número");
            numero = Integer.valueOf(entrada.readLine());

            while(numero != 0){

                suma += numero;
                promedio = suma/contador;

                if(numero>mayor){
                    mayor=numero;
                }else if((numero<menor)){
                    menor = numero;
                }

                System.out.println("Ingrese un número distinto de 0");
                numero = Integer.valueOf(entrada.readLine());
                contador++;
            }

            System.out.println("El promedio de nros. ingresados es: "+promedio);
            System.out.println("El mayor valor ingresado fue: "+mayor);
            System.out.println("El menor valor ingresado fue: "+menor);
        }   
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}