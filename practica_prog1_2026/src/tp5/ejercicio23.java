package tp5;
/*23. Hacer un programa que devuelva la posición de inicio y fin de la
primera secuencia de números distinta de ceros.
*/
public class ejercicio23 {

    public static final int MAX = 20;
    public static void main(String[] args) {
        int [] secuencias = {0,1,3,4,0,0,0,1,7,4,2,7,3,0,0,0,2,1,0,0};

        
        int ini = buscarInicio(secuencias, secuencias[0]);
        System.out.println("inicio de primera secuencia: "+ini);

        int fin = buscarFin(secuencias, ini);
        System.out.println("fin de secuencia: "+fin);
    }

        public static int buscarInicio(int [] arreglo, int pos){
        while (pos < MAX && arreglo[pos] == 0) {
            pos++;
        }
        return pos;
    }

    public static int buscarFin(int [] arreglo, int pos){
        while(pos < MAX && arreglo[pos] != 0){
            pos++;
        }
        return pos-1;
    }
}
