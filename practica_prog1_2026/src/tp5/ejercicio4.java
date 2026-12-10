package tp5;

/*Buscar un elemento en un arreglo de caracteres ya cargado de
tamaño 10 y mostrar la/s posición/es del elemento, en caso de no
estar indicarlo también.
 */

public class ejercicio4{
    public static void main(String[] args) {
        char [] arreglo = {'l','u','c','a','s','a','y','a','l','a'};

        System.out.println("Ingrese el elemento a buscar: ");
        char elemento = Utils.leerChar();
        buscar_elemento_en_arreglo(arreglo,elemento);
    }

    public static void buscar_elemento_en_arreglo(char [] arreglo, char elemento){
        int contador = 0;

        for(int i=0;i<arreglo.length;i++){
            if(arreglo[i]==elemento){
                System.out.println("El elemento se encuentra en la posición ["+i+"]");
                contador++;
            }
        }

        if(contador == 0){
            System.out.println("El elemento buscado: ("+elemento+"), NO se encuentra en el arreglo.");
        }
    }
}