package tp6;
/*
1. Hacer un programa que dada una matriz de enteros de tamaño
5*10 que se encuentra precargada, invierta el orden del contenido
por fila. Este intercambio no se debe realizar de manera explícita,
hay que hacer un método que incluya una iteración de
intercambio.
 */
public class ejercicio1v2 {

    public static final int MAXC = 10;
    public static final int MAXF = 5;
    public static void main(String[] args) {
        
        int [][] matriz = {{1,2,3,4,5,6,7,8,9,10},{11,12,13,14,15,16,17,18,19,20},{21,22,23,24,25,26,27,28,29,30},{31,32,33,34,35,36,37,38,39,40},{41,42,43,44,45,46,47,48,49,50}};
        System.out.println("matriz original:\n");
        mostrar_matriz(matriz);
        procesar_matriz(matriz);
        System.out.println("\nmatriz invertida:\n");
        mostrar_matriz(matriz);
    }

    public static void mostrar_matriz(int [][] matriz){
        for(int f = 0;f<MAXF;f++){
            for(int c = 0;c<MAXC;c++){
                System.out.print(matriz[f][c]+" ");
            }
            System.out.println(" ");
        }
    }

    public static void procesar_matriz(int [][] matriz) {
        for(int f = 0;f<MAXF;f++){
            invertir_fila(matriz[f]);
        }
    }

    public static void invertir_fila(int [] arreglo){
        int pos = 0;
        int pos1 = MAXC-1;
        int aux = -1;

        while(pos < pos1){
            aux = arreglo[pos];
            arreglo[pos] = arreglo[pos1];
            arreglo[pos1] = aux;

            pos++;
            pos1--;
        }
    }
}
