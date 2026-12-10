package tp1;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio7{
    public static void main (String[]args){
        float num1, num2, num3, resultado;

        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese el primer número");
            num1 = Float.valueOf(entrada.readLine());
            System.out.println("Ingrese el segundo número");
            num2 = Float.valueOf(entrada.readLine());
            System.out.println("Ingrese el tercer número");
            num3 = Float.valueOf(entrada.readLine());

            resultado = ((num1 / num2) - num3);

            System.out.println("El resultado es: "+resultado);
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}