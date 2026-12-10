package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/*Escribir un programa que mientras que el usuario ingrese un
número entero distinto de 0, pida ingresar otro número entero y lo
imprima. */

public class ejercicio8 {
    public static void main (String[] args){

        int numero;

        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un número distinto de 0");
            numero = Integer.valueOf(entrada.readLine());
            while(numero != 0){
                System.out.println("Número ingresado: "+numero);
                System.out.println("Ingrese otro número");
                numero = Integer.valueOf(entrada.readLine());
            }
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}