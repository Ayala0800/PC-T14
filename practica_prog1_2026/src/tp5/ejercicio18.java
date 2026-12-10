package tp5;
/*18. Hacer un programa que dado un arreglo de enteros de tamaño
10 que se encuentra precargado, solicite al usuario un número
entero y elimine la primera ocurrencia del número (un número
igual) en el arreglo (si existe). Para ello tendrá que buscar la
posición y si está, realizar un corrimiento a izquierda (queda una
copia de la última posición del arreglo en la anteúltima posición). */

public class ejercicio18 {

    public static final int MAX = 10;
    public static void main(String[] args) {
        int [] arreglo = {3,4,5,6,8,9,12,15,22,45};
        mostrarArreglo(arreglo);

        System.out.println("Ingrese elemento del arreglo a borrar:");
        int elemento = Utils.leerInt();

        eliminar_elemento_de_arreglo(arreglo, elemento);
        mostrarArreglo(arreglo);
    }

    public static void mostrarArreglo(int [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }

    public static void eliminar_elemento_de_arreglo(int [] arreglo, int elemento){
        int posicion_a_eliminar = obtener_posicion_del_elemento(arreglo, elemento);
        if (posicion_a_eliminar >= MAX) {
            System.out.println("El numero buscado no existe en el arreglo");
        } else if (posicion_a_eliminar == MAX - 1) {
            arreglo[posicion_a_eliminar] = 0; // o -1, para indicar posición vacía
        } else {
            corrimiento_izquierda(arreglo, posicion_a_eliminar);
        }
    }

    public static int obtener_posicion_del_elemento(int [] arreglo, int elemento){
        int contador_apariciones = 0;
        int pos = 0;
        while(pos<MAX && contador_apariciones<1){
            if (arreglo[pos]==elemento) {
                contador_apariciones++;
            }else{
                pos++;
            }
        }
        return pos;
    }

    public static void corrimiento_izquierda(int[] arr, int pos) {
        while (pos < MAX - 1) {
            arr[pos] = arr[pos + 1];
            pos++;
        }
    }
}