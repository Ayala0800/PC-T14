package tp5;

/*2. Hacer un programa que dado un arreglo ya cargado con 10
enteros, calcule el promedio y lo muestre por la consola.
 */

public class ejercicio2{
    public static void main (String[]args){

        int [] arreglo = {3,4,7,1,7,3,9,7,5,3};

        double promedio = obtener_promedio(arreglo);

        System.out.println("El promedio de valores del arreglo es: "+promedio);
    }

    public static double obtener_promedio(int [] arreglo){

        int pos = 0;
        int suma = 0;
        //recorro arreglo
        while(pos < arreglo.length){
            suma += arreglo[pos];
            pos++;
        }

        System.out.println("valor de POS: "+pos);
        System.out.println("valor de suma: "+suma);

        return (double)suma/pos; //casteo a double para que de preciso.
    }
}