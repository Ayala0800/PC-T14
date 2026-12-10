package tp1;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio5 {
    public static void main(String[]args){
        //variables
        int edad;
        String nombre;
        float altura;
        String ocupacion;

        try{ //declaro Input's
            BufferedReader edadInput = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader nombreInput = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader alturaInput= new BufferedReader(new InputStreamReader(System.in));
            BufferedReader ocupacionInput = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese su nombre: ");
            nombre = nombreInput.readLine(); //asigno valor a variable de tipo String

            System.out.println("Ingrese su edad: ");
            edad = Integer.valueOf(edadInput.readLine()); //asigno valor a variable de tipo Integer

            System.out.println("Ingrese su altura: ");
            altura = Float.valueOf(alturaInput.readLine());//asigno valor a variable de tipo Float

            System.out.println("Ingrese su ocupación: ");
            ocupacion = ocupacionInput.readLine(); //asigno valor a variable de tipo String

            System.out.println("\nRespuestas:\n"); //utilizo \n para dar saltos de linea

            //muestro en consola
            System.out.println("Nombre: "+nombre);
            System.out.println("Edad: "+edad);
            System.out.println("Altura: "+altura);
            System.out.println("Ocupación: "+ocupacion+"\n");
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
    
}