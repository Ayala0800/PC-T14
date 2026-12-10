package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* Escribir un programa que mientras el usuario ingrese un número
entero menor que 100 y mayor a 1, muestre por pantalla si el
número es múltiplo de 2 y múltiplo de 3 simultáneamente. (¿Los
valores mencionados en el enunciado deberían ser constantes?.
De a poco habría que definirlos como constantes).*/

public class ejercicio6 {
    public static void main(String[] args) {
        
        int numero;
        final int max = 100;
        final int min = 1;

        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un número: ");
            numero = Integer.valueOf(entrada.readLine());

            while((numero>min)&&(numero<max)){
                if((numero%2==0)&&(numero%3==0)){
                    System.out.println("El número ingresado es multiplo de 2 y de 3 simultaneamente");
                }
                else{
                    System.out.println("El número ingresado NO es multiplo de 2 y de 3 simultaneamente");
                }

                System.out.println("Ingrese otro número: ");
                numero = Integer.valueOf(entrada.readLine());
            }
        } catch (Exception e) {
            System.out.println("ERROR: debe ingresar un número mayor a 1 y menor a 100");
        }
    }
}