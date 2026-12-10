package tp5;
/*5. Hacer un programa que dado un arreglo de caracteres de tamaño
MAX que se encuentra cargado, invierta el orden del contenido. */
public class ejercicio5 {

    public static final int MAX = 10;
    public static void main(String[]args) {
        char [] arreglo = {'l','u','c','a','s','a','y','a','l','a'};

        invertir_arreglo(arreglo);
        mostrarArreglo(arreglo);

    }

    public static void invertir_arreglo(char [] arreglo){
        int pos = 0;
        int pos1 = MAX-1;
        char aux = ' ';

        while(pos < pos1){
            aux = arreglo[pos];
            arreglo[pos] = arreglo[pos1];
            arreglo[pos1] = aux;

            pos++;
            pos1--;
        }
    }

        public static void mostrarArreglo(char [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }
}