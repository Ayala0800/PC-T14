package tp5;
/*24. Hacer un programa que devuelva la posición de inicio y fin de la
secuencia de números distintos de ceros cuya suma del contenido
sea may */
public class ejercicio24 {

    public static final int MAX = 20;

    public static void main(String[] args) {
        int [] secuencias = {0,1,3,4,0,0,0,1,7,4,2,7,3,0,0,0,2,1,0,0};

        encontrar_secuencia_mayor(secuencias);
    }

    public static void encontrar_secuencia_mayor(int[] arreglo) {
        int inicio = 0;
        int fin = -1;
        int inicio_mayor = 0;
        int fin_mayor = -1;
        int suma_max = 0;

        while(inicio < MAX){
            inicio = buscarInicio(arreglo, fin+1);
            if (inicio < MAX) {
                fin = buscarFin(arreglo, inicio);
                int suma_sec = obtener_suma_sec(arreglo, inicio, fin);
                if(suma_sec>suma_max){
                    suma_max = suma_sec;
                    inicio_mayor = inicio;
                    fin_mayor = fin;
                }
            }
        }

        System.out.println("inicio de la secuencia mayor: "+inicio_mayor);
        System.out.println("fin de la secuencia mayor: "+fin);
        System.out.println("\nsuma= "+suma_max);
    }

    public static int obtener_suma_sec(int [] arreglo, int inicio, int fin){
        int suma = 0;
        for(int i = inicio; i<=fin;i++){
            suma += arreglo[i];
        }
        return suma;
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
