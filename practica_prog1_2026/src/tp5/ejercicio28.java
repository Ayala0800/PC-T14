package tp5;
/*28. Hacer un programa que elimine de un arreglo todas las
ocurrencias de una secuencia patrón dada por otro arreglo.
 */


public class ejercicio28{
    public static final int MAX = 20;
    public static void main(String[] args) {
        int [] secuencias = {0,1,3,4,0,0,0,1,7,4,2,7,3,0,0,0,2,1,0,0};
        int [] arreglo_a = {0,0,0,2,1,0,0,1,7,4,2,7,3,0};
        System.out.println("arreglo original");
        mostrarArreglo(secuencias);
        System.out.println("\narreglo a: ");
        mostrarArreglo(arreglo_a);
        System.out.println("\narreglo modificado: ");
        eliminar_ocurrencias(secuencias, arreglo_a);
        mostrarArreglo(secuencias);
    }

        public static void mostrarArreglo(int [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }

    public static void eliminar_ocurrencias(int [] secuencias, int [] arreglo_a){
        int ini_s = 0;
        int fin_s = -1;

        while(ini_s < MAX){
            ini_s = buscarInicio(secuencias, fin_s+1);
            if(ini_s < MAX){
                fin_s = buscarFin(secuencias, ini_s);
                int tamanio_s = fin_s - ini_s + 1;
                if(existe_en_arreglo(secuencias, ini_s, fin_s, tamanio_s, arreglo_a)){
                    eliminar_secuencia(secuencias, ini_s, fin_s);
                    fin_s = ini_s - 1; // reacomoda el índice para no saltear lo que se corrió
                }
            }
        }
    }
    //Tenés que borrar siempre sobre la misma posición ini_s tantas veces
    // como elementos tenga la secuencia:
    public static void eliminar_secuencia(int[] secuencias, int ini_s, int fin_s) {
    int tamanio = fin_s - ini_s + 1;
    for (int i = 0; i < tamanio; i++) {
        corrimiento_izquierda(secuencias, ini_s);
    }
}

        public static void corrimiento_izquierda(int[] arr, int pos) {
        while (pos < MAX - 1) {
            arr[pos] = arr[pos + 1];
            pos++;
        }
    }

    public static boolean existe_en_arreglo(int [] secuencias, int ini_s, int fin_s, int tamanio_s, int [] arreglo_a){
        //verifico si la sec recibida x parametro es igual a la que está en b, debo buscar b
        //primero consulto si tamaños son ==

        int ini_a = 0;
        int fin_a = -1;
        boolean existe = false;
        
        while(ini_a < arreglo_a.length){
            ini_a = buscarInicio(arreglo_a, fin_a+1);
            if (ini_a < arreglo_a.length){
                fin_a=buscarFin(arreglo_a, ini_a);
                int tamanio_a = fin_a - ini_a + 1;
                if (tamanio_a == tamanio_s) {
                    if(son_iguales(secuencias, ini_s, fin_s, arreglo_a, ini_a, fin_a)){
                        existe = true;
                    }
                }
            }
        }
        
        return existe;
    }

    public static boolean son_iguales(int [] sec, int ini_s, int fin_s, int [] arreglo_a, int ini_a, int fin_a){
        
        boolean iguales = true;
        
        while(ini_s <= fin_s && iguales){
            if(sec[ini_s] != arreglo_a[ini_a]){
                iguales = false;
            }
            ini_s++;
            ini_a++;
        }

        return iguales;
    }

    public static int buscarInicio(int [] arreglo, int pos){
        while (pos < arreglo.length && arreglo[pos] == 0) {
            pos++;
        }
        return pos;
    }
    public static int buscarFin(int [] arreglo, int pos){
        while(pos < arreglo.length && arreglo[pos] != 0){
            pos++;
        }
        return pos-1;
    }
}