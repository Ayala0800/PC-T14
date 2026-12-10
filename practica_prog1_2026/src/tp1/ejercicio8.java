package tp1;
public class ejercicio8 {
    public static void main(String[]args){
        boolean falso = false;
        boolean verdadero = true;
        try{
            System.out.println("\nTablada de verdad operador 'AND':\n");

            System.out.println("False AND False es: "+(falso && falso));
            System.out.println("False AND True es: "+(falso && verdadero));
            System.out.println("True AND False es: "+(verdadero && falso));
            System.out.println("True AND True es: "+(verdadero && verdadero)+"\n");


            System.out.println("Tablada de verdad operador 'OR':\n");

            System.out.println("False OR False es: "+(falso || falso));
            System.out.println("False OR True es: "+(falso || verdadero));
            System.out.println("True OR False es: "+(verdadero || falso));
            System.out.println("True OR True es: "+(verdadero || verdadero));
        }
        catch (Exception exc){
            System.out.println(exc);
        }
    }
}