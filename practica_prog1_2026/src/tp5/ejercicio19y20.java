package tp5;
/*19. Hacer un programa que dado un arreglo de enteros de tamaño
10 que se encuentra precargado, solicite al usuario un número
entero y elimine todas las ocurrencia de número en el arreglo.
Mientras exista (en cada iteración tiene que buscar la posición
dentro del arreglo) tendrá que usar la posición para realizar un
corrimiento a izquierda (quedarán tantas copias de la última
posición del arreglo como cantidad de ocurrencias del número).*/

public class ejercicio19y20 {

    public static final int MAX = 10;

    public static void main(String[] args) {
        int [] arreglo = {3,22,5,45,8,9,22,15,22,45};
        mostrarArreglo(arreglo);

        System.out.println("Ingrese elemento del arreglo a borrar:");
        int elemento = Utils.leerInt();

        eliminar_elemento_de_arreglo(arreglo, elemento); //paso el elemento que quiero eliminar.

        mostrarArreglo(arreglo);
    }

    public static void eliminar_elemento_de_arreglo(int [] arreglo, int elemento){
        //int posicion_a_eliminar = obtener_posicion_del_elemento(arreglo, elemento);

        for(int i = 0; i < MAX;i++){
            if(arreglo[i]==elemento){
                if(elemento == arreglo[MAX-1]){ //me aseguro de que si el elemnto a borrar coincide con el ultimo del arreglo, solo lo remplace x un numero.
                    arreglo[MAX-1] = -1;
                }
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
