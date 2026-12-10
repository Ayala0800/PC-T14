package tp1;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio6 {
    public static void main (String[]args){
        try{
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in)); //declaro la variable de tipo Buffer

            System.out.println("Ingrese el tipo de factura (A, B, C): ");
            char tipoFactura = entrada.readLine().charAt(0); //creo a la variable "tipoFactura" de tipo char y la defino de tipo "entrada" para char's

            System.out.println("Ingrese el número de factura: ");
            Integer numeroFactura = Integer.valueOf(entrada.readLine()); 

            System.out.println("Ingrese el nombre del cliente: ");
            String nombreCliente = entrada.readLine();

            System.out.println("Ingrese el nombre del producto 1: ");
            String producto1 = entrada.readLine();
            System.out.println("Ingrese el importe del producto 1: ");
            float importe1 = Float.valueOf(entrada.readLine());

            System.out.println("Ingrese el nombre del producto 2: ");
            String producto2 = entrada.readLine();
            System.out.println("Ingrese el importe del producto 2: ");
            float importe2 = Float.valueOf(entrada.readLine());
            
            //Muestro por consola
            System.out.println("--------------------------------------"); 
            
            System.out.println("Factura"+"\t\t"+tipoFactura+"\t"+"N "+numeroFactura);
            System.out.println("Nombre: "+nombreCliente);
            System.out.println("Producto"+"\t\t"+"Importe");
            System.out.println(producto1+"\t\t\t"+importe1);
            System.out.println(producto2+"\t\t\t"+importe2);
            float importeTotal=importe1+importe2;
            System.out.println("Importe total"+"\t\t"+importeTotal);

        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }   
}