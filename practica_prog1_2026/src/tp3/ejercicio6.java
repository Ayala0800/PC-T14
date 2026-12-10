package tp3;
import java.io.BufferedReader;
import java.io.InputStreamReader;
/*mientras el usuario cargue desde teclado un carácter letra minúscula, llame a un método que
imprime por pantalla la tabla de multiplicar del 9. */
public class ejercicio6{
    public static void main(String[]args){
        char caracter;
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese un caracter para iniciar (0 para salir)");
            caracter = entrada.readLine().charAt(0);

            while(caracter != 0){
                System.out.println("Ingrese una letra minuscula, (0 para salir)\n");
                caracter = entrada.readLine().charAt(0);

                if((caracter>='a')&&(caracter <='z')&&(caracter != 0)){
                    imprimirTabla9();
                }else{
                    System.out.println("El carácter ingresado no es una letra minúscula.");
                }
                
                System.out.println("Ingrese una letra minuscula, (0 para salir)\n");
                caracter = entrada.readLine().charAt(0);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void imprimirTabla9(){
        for (int i = 1 ; i <= 10; i++) {
            System.out.println(9*i); 
        }
    }
}