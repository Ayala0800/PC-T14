package tp3;
/*dado un número entero con valor inicial 1, haga una iteración incrementando el número de a uno hasta un
valor MAX = 4 (constante). Mientras itera deberá imprimir el
número. Luego invocarlo desde el programa principal y cuando
termina imprimir por pantalla “terminó”. */

public class ejercicio5 {
    public static void main (String[]args){
        iteracion(); 
        System.out.println("terminó");
    }

    public static void iteracion(){
        final int MAX = 4;
        try {
            for(int entero = 1; entero<=MAX;entero++){
                System.out.println("valor de entero: "+entero);
            }
        }
        catch (Exception exc) {
            System.out.println("error");
        } 
    } 
}