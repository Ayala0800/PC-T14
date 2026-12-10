package tp5;

public class ejercicio16 {
    /*Implementar un método que realice un corrimiento a izquierda
en un arreglo ordenado de tamaño MAX=10 a partir de una
posición. */
    public static final int MAX = 10;
    public static void main(String[] args) {
        int [] arreglo = {3,4,5,6,8,9,12,15,22,45};

        System.out.println("ingresar posición a eliminar: ");
        int posicion = Utils.leerInt();

        corrimiento_izquierda(arreglo, posicion);
        mostrarArreglo(arreglo);
    }

    public static void corrimiento_izquierda(int[] arr, int pos) {
        while (pos < MAX - 1) {
            arr[pos] = arr[pos + 1];
            pos++;
        }
    }

    public static void mostrarArreglo(int [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }
}
