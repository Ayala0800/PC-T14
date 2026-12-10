package tp5;


public class ejercicio1 {

    static final int MAXA = 15;
    public static void main(String[]args) {

        int [] A = new int [15];
        int pos = 0;
        while(pos < MAXA){
            System.out.println("Ingrese un valor para la posición ["+pos+"]:");
            int numero = Utils.leerInt();
            if(numero >= 1 && numero <= 12){
                A[pos]= numero;
                pos++;
            }else{
                System.out.println("ERROR: El número ingresado no está entre 1 y 12");
            }
        }

        mostrarArreglo(A);
    }

    public static void mostrarArreglo(int [] arreglo){
        for(int i=0;i<arreglo.length;i++){
            System.out.print("|"+arreglo[i]+"|");
        }
    }
}
