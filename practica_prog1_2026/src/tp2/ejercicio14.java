package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/*Pedir por consola el ingreso de 10 números enteros positivos.
Contar cuántas veces se ingresaron números pares y mostrarlo
por pantalla.*/

public class ejercicio14 {
    public static void main (String[] args){

        final int minimo = 1;
        final int maximo = 10;
        int numero;
        int contador = 0;

        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            for(int i=minimo;i<=maximo;i++){
                System.out.println("Ingrese el número #"+i+": ");
                numero = Integer.valueOf(entrada.readLine());
                if((numero%2==0)&&(numero > 0)){
                    contador = contador + 1;
                }
            }
            System.out.println("Se ingresaron " + contador + " números pares.");
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}