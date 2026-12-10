package tp5;

/*22. Hacer un programa que elimine los valores pares en un arreglo
de tamaño MAX=10.*/

//1- recorrer arreglo
//2- comparar, si arreglo en i mod 2 == 0:
//3- corrimiento a izq en pos i.
//4- muestro resultado.

public class ejercicio22 {

    public static final int MAX = 10;
    public static void main(String[] args) {
        int [] arreglo = {3,22,5,45,8,9,22,15,22,45};
        System.out.println(""/*salto de linea*/);
        mostrarArreglo(arreglo);
        System.out.println(""/*salto de linea*/);
        eliminar_valores_pares(arreglo);
        System.out.println("Arreglo sin elementos pares:");
        mostrarArreglo(arreglo);
        System.out.println(""/*salto de linea*/);
    }

    public static void eliminar_valores_pares(int [] arreglo){
        for(int i = 0; i < MAX; i++){
            if(arreglo[i] % 2 == 0){
                corrimiento_izquierda(arreglo, i);
            }
        }
    }

    public static void mostrarArreglo(int [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }

    public static void corrimiento_izquierda(int[] arr, int pos) {
        while (pos < MAX - 1) {
            arr[pos] = arr[pos + 1];
            pos++;
        }
    }
}
