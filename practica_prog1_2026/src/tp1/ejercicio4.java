package tp1;
import java.io.BufferedReader;
import java.io.InputStreamReader;
/*--------------------------------------------------------------------------------------------------------------------------------------------- */
public class ejercicio4 {
    public static void main (String[]args){
        int num1, num2, num3, num4, num5; //declaro 5 variables para cada uno de los input's.
        try{
            //declaro los 5 input's q voy a utilizar.
            BufferedReader entero1 = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader entero2 = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader entero3 = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader entero4 = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader entero5 = new BufferedReader(new InputStreamReader(System.in));

            //defino el valor de cada input para cada variable, es decir la var "num1" ahora es igual al valor del input "entero1"
            System.out.println("Ingrese un número: ");
            num1 = Integer.valueOf(entero1.readLine());
            
            System.out.println("Ingrese otro número: ");
            num2 = Integer.valueOf(entero2.readLine());
            
            System.out.println("Ingrese otro número: ");
            num3 = Integer.valueOf(entero3.readLine());
            
            System.out.println("Ingrese otro número: ");
            num4 = Integer.valueOf(entero4.readLine());
            
            System.out.println("Ingrese otro número: ");
            num5 = Integer.valueOf(entero5.readLine());

            //Imprimo por consola cada una de las variables en orden inverso.
            System.out.println("Los números ingresados fueron: " +num5+" "+num4+" "+num3+" "+num2+" "+num1);
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}