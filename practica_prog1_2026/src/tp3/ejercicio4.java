package tp3;
import java.io.BufferedReader;
import java.io.InputStreamReader;
/*mientras que el usuario ingrese un número distinto de 0, pida ingresar otros dos números e imprima
el resultado de la multiplicación entre los dos últimos números ingresados. */

public class ejercicio4{
    public static int numero;
    public static void main (String[]args){
        try {
            System.out.println("Ingrese un número distinto de 0 para iniciar: ");
            pedirNumero();
            while(numero!=0){
                System.out.print("\nIngrese un numero para multiplicar: ");
                int n1 = pedirNumero();

                System.out.print("\nIngrese otro numero para multiplicar: ");
                int n2 = pedirNumero();

                int multiplicación = (n1*n2);

                System.out.println("\nla multiplicacion entre los dos numeros es: "+multiplicación);
                
                System.out.print("\nIngrese un nro. distinto de 0 para continuar: ");
                pedirNumero();
            }
        } catch (Exception exc) {
            System.out.println("exc");
        }
    }
    public static int pedirNumero(){
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
            numero = Integer.valueOf(entrada.readLine());
        }
        catch (Exception exc) {
            System.out.println("error");
        }
        return numero;
    }
}