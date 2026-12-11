package tp5;
/*26. Hacer un programa que devuelva la posición de inicio y de fin
de la secuencia de mayor tamaño */
public class ejercicio26 {
    public static final int MAX = 20;
    public static void main(String[] args) {
        int [] secuencias = {0,1,3,4,0,0,0,1,7,4,2,7,3,0,0,0,2,1,0,0};

        obtener_sec_mayor(secuencias);
    }

    public static void obtener_sec_mayor(int [] arreglo){
        int inicio = 0;
        int fin = -1;
        int inicio_mayor = 0;
        int fin_mayor = -1;
        int tamanio_mayor = 0;

        while(inicio < MAX){
            inicio = buscarInicio(arreglo, fin+1);
            if(inicio < MAX){
                fin = buscarFin(arreglo, inicio);
                int tamanio_sec = fin - inicio + 1;
                if(tamanio_sec > tamanio_mayor){
                    tamanio_mayor = tamanio_sec;
                    inicio_mayor = inicio;
                    fin_mayor = fin;
                }
            }
        }

        System.out.println("tamaño sec mayor: "+tamanio_mayor);
        System.out.println("inicio: "+inicio_mayor);
        System.out.println("fin: "+fin_mayor);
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
