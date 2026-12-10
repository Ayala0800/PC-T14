package tp5;

/*Hacer un programa que dado un arreglo de enteros de tamaño 10
que se encuentra cargado, obtenga la cantidad de números pares
que tiene y la imprima.
 */

public class ejercicio6 {
    public static final int MAX=10;

    public static void main(String[] args) {
        int [] arreglo = {2,3,2,1,2,3,9,2,5,3};

        System.out.println("Cantidad de nros pares en el arreglo: "+obtener_cant_pares(arreglo));
    }

    public static int obtener_cant_pares(int [] arreglo){
        int cantidad = 0;
        for(int i = 0;i<MAX;i++){
            if(arreglo[i]%2==0){
                cantidad++;
            }
        }
        return cantidad;
    }

}