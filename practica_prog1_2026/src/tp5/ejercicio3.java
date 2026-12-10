package tp5;
/*Con el mismo arreglo del ejercicio anterior informe por pantalla
cuantos elementos del mismo están por encima del promedio
calculado. */
public class ejercicio3 {
    public static void main (String[]args){

        int [] arreglo = {3,4,7,1,7,3,9,7,5,3};

        double promedio = obtener_promedio(arreglo);

        System.out.println("El promedio de valores del arreglo es: "+promedio);
        System.out.println("Cantidad de valores por encima del promedio: "+contar_valores_mayores_a_prom(arreglo, promedio));
    }

    public static int contar_valores_mayores_a_prom(int [] arreglo, double promedio){

        int cantidad = 0;

        for(int i=0; i<arreglo.length; i++){
            if(arreglo[i]>promedio){
                cantidad++;
            }
        }

        return cantidad;
    }

    public static double obtener_promedio(int [] arreglo){

        int pos = 0;
        int suma = 0;
        //recorro arreglo
        while(pos < arreglo.length){
            suma += arreglo[pos];
            pos++;
        }

        return (double)suma/pos; //casteo a double para que de preciso.
    }
}