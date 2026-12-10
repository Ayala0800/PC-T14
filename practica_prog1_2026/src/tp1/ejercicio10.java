package tp1;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio10 {
    public static void main(String[]args){
        int num1,num2; 
        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese el 1er. número:");
            num1 = Integer.valueOf(entrada.readLine());

            System.out.println("Ingrese el 2do. número:");
            num2 = Integer.valueOf(entrada.readLine());

            System.out.println("¿El 1er. número es mayor al 2do?: " + (num1 > num2));

            System.out.println("¿Ambos números son múltiplos de 2?: "+((num1%2==0)&&(num2%2==0))); //solo si ambos nros. son multiplos de 2 será true.
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }    
}