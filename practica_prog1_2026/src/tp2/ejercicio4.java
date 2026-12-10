package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio4 {
    public static void main(String[] args) {
        int numero;
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un numero entre 0 y 999");
            numero = Integer.valueOf(entrada.readLine());

            if(numero >= 100){
                System.out.println("el número ingresado tiene 3 digitos: "+numero);
            }else if(numero >= 10){
                System.out.println("el número ingresado tiene 2 digitos");
            }else{
                System.out.println("el número ingresado tiene 1 digito");
            }
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}
