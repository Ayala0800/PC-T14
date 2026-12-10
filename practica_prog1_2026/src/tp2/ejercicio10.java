package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;
/*Escribir un programa que mientras que el usuario ingrese un
número entero entre 1 y 10 inclusive, lleve la suma de los
números ingresados. Finalmente, cuando sale del ciclo muestre
por pantalla el resultado de la suma.*/

public class ejercicio10 {
    public static void main (String[] args){
        int numero;
        int suma = 0;

        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un número");
            numero = Integer.valueOf(entrada.readLine());

            while((numero>= 1)&&(numero <= 10)){
                suma += numero;

                if((numero>= 1)&&(numero <= 10)){
                    System.out.println("Ingrese un número");
                    numero = Integer.valueOf(entrada.readLine());
                }
            }
            System.out.println("La sumatoria de los numeros ingresados es: "+suma);
        }

        catch (Exception exc){
            System.out.println(exc);
        }
    }
}