public class final_diciembre2025 {

    public static final int MAXC = 19;
    public static final int MAXF = 4;
    public static final char SEP = ' ';
    public static void main(String[] args) {
        char [][] Q = {
            {' ','H','H','S',' ','S','O','O',' ','N','a','C','l',' ','N','a','C','l',' ','N','a','O','H',' '},
            {' ','C','a','O','H','O','H',' ','C','a','C','O','O','O',' ',' ',' ',' ',' '},
            {' ','N','a','N','O','O','O',' ','S','O','O',' ','H','H','S',' ',' ',' ',' '},
            {' ','M','g','O',' ','N','H','H','H',' ','N','a','H','C','O','O','O',' ',' '}
        };

        char [][] F = {
            {' ','N','a','C','l',' ','H','H','S',' ',' ',' ',' ',' ',' ',' ',' ',' ',' '},
            {' ','S','O','O',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' '},
            {' ','S','O','O',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' '},
            {' ','S','O','O',' ','N','H','H','H',' ',' ',' ',' ',' ',' ',' ',' ',' ',' '}
        };
        System.out.println("matriz original:\n");
        mostrar_matriz(Q);
        System.out.println("\n matriz F:\n");
        mostrar_matriz(F);
        procesar_matriz(Q, F);
        System.out.println("\nmatriz luego de procesar:\n");
        mostrar_matriz(Q);
    }

    public static void mostrar_matriz(char [][] matriz){
        for(int f = 0;f<MAXF;f++){
            for(int c = 0;c<MAXC;c++){
                System.out.print(matriz[f][c]+" ");
            }
            System.out.println(" ");
        }
    }

    public static void procesar_matriz(char [][] matrizQ, char [][] matrizF){

        int cantidad_eliminaciones = 0;
        int cantidad_mayor = 0;
        int fila_con_mayor_cant = -1;

        for(int fila = 0; fila<MAXF;fila++){
            cantidad_eliminaciones = procesar_fila(matrizQ[fila], matrizF[fila]);
            if(cantidad_eliminaciones > cantidad_mayor){
                cantidad_mayor = cantidad_eliminaciones;
                fila_con_mayor_cant = fila;
            }
        }

        System.out.println("día con mayor eliminaciones: "+fila_con_mayor_cant);
        System.out.println("cantidad de eliminaciones en el dia: "+cantidad_mayor);
    }

    public static int procesar_fila(char [] filaQ, char [] filaF){
        int eliminaciones = 0;
        int iniQ = 0;
        int finQ = -1;
        //1- busco secuencias en Q:
        while(iniQ < MAXC){
            iniQ = buscarInicio(filaQ, finQ+1);
            if (iniQ < MAXC) {
                finQ = buscarFin(filaQ, iniQ);
                int tamanio_sec_Q = finQ - iniQ + 1; //una vez q encontre secuencia, calculo su tamaño.
                if(existe_en_fila_de_F(filaQ, iniQ, finQ, tamanio_sec_Q, filaF)){
                    //elimino la secuencia de la fila Q
                    eliminar_secuencia(filaQ, iniQ, finQ);
                    eliminaciones++;
                    finQ = iniQ - 1; // reacomoda el índice para no saltear lo que se corrió
                }
            }
        }

        return eliminaciones;
    }

    public static void eliminar_secuencia(char [] filaQ, int iniQ, int finQ){
        int tamanio = finQ - iniQ + 1;
        for(int i = 0; i<tamanio;i++){
            corrimiento_izquierda(filaQ, iniQ);
        }
    }

        public static void corrimiento_izquierda(char[] arr, int pos) {
        while (pos < MAXC - 1) {
            arr[pos] = arr[pos + 1];
            pos++;
        }
    }

    public static boolean existe_en_fila_de_F(char [] filaQ, int iniQ, int finQ, int tamanio_sec_Q, char [] filaF){
        //verifico si la secuencia recibida x parametros existe en la filaF, busco primero secuencias en F.
        //comparo tamaños antes de ver si son iguales.

        int iniF = 0;
        int finF = -1;
        boolean existe = false;

        while(iniF < MAXC){
            iniF = buscarInicio(filaF, finF+1);
            if(iniF < MAXC){
                finF = buscarFin(filaF, iniF);
                int tamanio_sec_F = finF - iniF + 1;
                if(tamanio_sec_F == tamanio_sec_Q){
                    //verifico si son identicas.
                    if(son_iguales(filaQ, filaF, iniQ, finQ, iniF, finF)){
                        existe = true;
                    }
                }
            }
        }
        return existe;
    }

    public static boolean son_iguales(char [] filaQ, char [] filaF, int iniQ, int finQ, int iniF, int finF){
        boolean iguales = true;

        while(iniQ <= finQ && iguales){
            if(filaQ[iniQ] != filaF[iniF]){
                iguales = false;
            }
            iniQ++;
            iniF++;
        }

        return iguales;
    }

    public static int buscarInicio(char [] fila, int pos){
        while (pos < MAXC && fila[pos] == SEP) {
            pos++;
        }
        return pos;
    }

    public static int buscarFin(char [] fila, int pos){
        while(pos < MAXC && fila[pos] != SEP){
            pos++;
        }
        return pos-1;
    }
}
