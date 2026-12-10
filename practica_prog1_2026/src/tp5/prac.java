package tp5;
import java.util.Random;

/* ordenar un arreglo de enteros de menor a mayor, metodo de "burbujeo" o comparación*/

public class prac {
    public static final int MAX=10;
    public static final int MINVALOR=1;
    public static final int MAXVALOR=10;

    public static void cargarArregloRandom(int[] arr_enteros) { //arreglo con valores randoms del 1 al 10

        Random r = new Random();
        for(int pos=0;pos < MAX; pos++){
            arr_enteros[pos]=(r.nextInt(MAXVALOR - MINVALOR +1)+ MINVALOR);
        }
    }
    public static void mostrarArregloEnteros(int[] arr_enteros){
        System.out.println("ARREGLO: ");
        for(int pos = 0; pos < MAX;pos++){
            System.out.print(arr_enteros[pos]+"|");
        }
        System.out.println(); //salto de linea
    }

    public static void ordenarArregloEnteros(int [] arr_enteros){ //nro. de la izquierda
        for(int i = 0; i < arr_enteros.length-1;i++){ //nro. de la derecha
            for(int j = i+1; j < arr_enteros.length;j++){
                if(arr_enteros[i] > arr_enteros[j]){
                    //intercambiar
                    int aux = arr_enteros[i];
                    arr_enteros[i] = arr_enteros[j];
                    arr_enteros[j] = aux;
                }
            }
        }
        mostrarArregloEnteros(arr_enteros);
    }

    public static void main(String[]args) {

        int[] arr_enteros = new int[MAX];
        cargarArregloRandom(arr_enteros);
        mostrarArregloEnteros(arr_enteros);
        System.out.println("\n");
        ordenarArregloEnteros(arr_enteros);

        try {
            
        } catch (Exception exc) {
            System.out.println(exc);
        }
    }
}
    