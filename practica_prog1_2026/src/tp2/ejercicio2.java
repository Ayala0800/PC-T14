package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio2 {
    public static void main(String[]Args){
        int nroMes, anio;
        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese el número de mes:");
            nroMes = Integer.valueOf(entrada.readLine());
            switch(nroMes){
                case 1: case 3: case 5: case 8: case 10: case 12:{
                    System.out.println("El mes "+nroMes+" tiene 31 dias");
                    break;
                }
                case 2:{
                    System.out.println("Ingrese numero de anio");
                    anio=Integer.valueOf(entrada.readLine());

                    if(((anio%4==0)&&(anio%100!=0)||(anio%400==0))){ //para saber si es año bisiesto en caso de ingresar el mes 2 (febrero)
                        System.out.println("El mes "+nroMes+" tiene 29 dias");
                        break;
                    }
                    else{
                        System.out.println("El mes "+nroMes+" tiene 28 dias");
                        break;
                    }
                }
                case 4: case 6: case 7: case 9: case 11:{
                    System.out.println("El mes "+nroMes+" tiene 30 dias");
                    break;
                }
                default:
                System.out.println("No es un numero de mes");
            }
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}