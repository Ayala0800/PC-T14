package tp3;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/*Escribir un diseño de programa que mientras que el usuario
ingrese un número natural, pida ingresar otro número cualquiera y
lo imprima.*/

public class ejercicio3 {
    public static int numero = -1; //var global inicializada.
    public static void main(String[]args) {
        try {
            pedirNumero();
            while(numero > 0){
                pedirNumero();
                System.out.println("el numero igresado fue: "+numero);
            }
        } catch (Exception exc) {
            System.out.println(exc);
        }
    }
    public static int pedirNumero(){
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("\nIngrese un número natural: ");
            numero = Integer.valueOf(entrada.readLine());
        }
        catch (Exception exc) {
            System.out.println("error");
        }
        return numero;
    }
}