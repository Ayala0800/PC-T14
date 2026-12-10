package tp5;
/*Implementar un método que realice un corrimiento a derecha
en un arreglo ordenado de tamaño MAX=10 a partir de una
posición */

public class ejercicio15y17 {
    public static final int MAX = 10;
    public static void main(String[] args) {
        int [] arreglo = {3,4,5,6,8,9,12,15,22,45};

        System.out.println("Elemento a ingresar en el arreglo: ");
        int elemento = Utils.leerInt();
        System.out.println("ingresar posición donde quiere ubicarlo: ");
        int posicion = Utils.leerInt();

        insertar_elemento_en_posicion(arreglo, elemento, posicion);
        mostrarArreglo(arreglo);
    }

    public static void insertar_elemento_en_posicion(int [] arreglo, int elemento, int posicion){
        corrimiento_derecha(arreglo, posicion);
        arreglo[posicion] = elemento;
    }

    public static void corrimiento_derecha(int [] arreglo, int pos){
        for(int i=MAX-1;i>pos;i--){
            arreglo[i] = arreglo[i-1];
        }
    }

    public static void mostrarArreglo(int [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }
}
