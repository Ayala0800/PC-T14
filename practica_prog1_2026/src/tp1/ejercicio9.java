package tp1;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio9 {
    public static void main(String[]args){
        int numero;
        float resultadoDiv2, resultadoDiv3, resultadoDiv4;
        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un número entero: ");
            numero = Integer.valueOf(entrada.readLine());

            resultadoDiv2 = (numero / 2);
            System.out.println("El resultado de "+numero+"/2 es: "+resultadoDiv2);

            resultadoDiv3 = (numero / 3);
            System.out.println("El resultado de "+numero+"/3 es: "+resultadoDiv3);

            resultadoDiv4 = (numero / 4);
            System.out.println("El resultado de "+numero+"/4 es: "+resultadoDiv4);
        }

        catch (Exception exc){
            System.out.println(exc);
        }
    }
}