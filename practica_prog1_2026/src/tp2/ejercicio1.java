package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ejercicio1 {
    public static void main(String[]args){
        int numero, numero1, numero2, numero3;

        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

        try{ //a: indicar si el número ingresado es positivo o negativo
            System.out.println("\nInciso A:\n");
            System.out.println("Ingrese un número:");
            numero = Integer.valueOf(entrada.readLine());

            if (numero < 0){
                System.out.println("el número "+numero+" es negativo");
            } else {
                System.out.println("el número "+numero+" es positivo");
            }
        }
        catch (Exception exc){
            System.out.println("ERROR: Debe ingrese un número entero");
        }

        try{ //b: solicitar un nro. e inidcar si es grande si es mayor a 100 o chico en caso contrario
            System.out.println("\nInciso B:\n");
            System.out.println("Ingrese un número:");
            numero = Integer.valueOf(entrada.readLine());

            if (numero > 100){
                System.out.println("Grande");
            }else{
                System.out.println("Chico");
            }
        }
        catch (Exception exc){
            System.out.println("ERROR: Debe ingresar un número entero");
        }

        try{ //c: solicite un nro. del 1 al 7 e imprima el día de la semana
            System.out.println("\nInciso C:\n");
            System.out.println("Ingrese un número del 1 al 7:");
            numero = Integer.valueOf(entrada.readLine());

            String nombreDelDia;

            switch (numero) {
                case 1:
                    nombreDelDia = "Lunes";
                    break;
                case 2:
                    nombreDelDia = "Martes";
                    break;
                case 3:
                    nombreDelDia = "Miércoles";
                    break;
                case 4:
                    nombreDelDia = "Jueves";
                    break;
                case 5:
                    nombreDelDia = "Viernes";
                    break;
                case 6:
                    nombreDelDia = "Sábado";
                    break;
                case 7:
                    nombreDelDia = "Domingo";
                    break;
                default:
                    nombreDelDia = "Día no válido para ese número";
                    break;
            }
            System.out.println("el número "+numero+ " corresponde al dia: "+nombreDelDia);
        }
        catch (Exception exc){
            System.out.println("ERROR: Debe ingresar un número entero entre 1 y 7");
        }

        try{ //d: solicitar una letra e imprimir si es vocal o consonante
            System.out.println("\nInciso D:\n");
            String letra, tipoLetra;
            System.out.println("Ingrese una letra:");
            letra = entrada.readLine();

            switch(letra){
                case "a":
                tipoLetra = "vocal";
                break;
                case "e":
                tipoLetra = "vocal";
                break;
                case "i":
                tipoLetra = "vocal";
                break;
                case "o":
                tipoLetra = "vocal";
                break;
                case "u":
                tipoLetra = "vocal";
                break;
                case "A":
                tipoLetra = "vocal";
                break;
                case "E":
                tipoLetra = "vocal";
                break;
                case "I":
                tipoLetra = "vocal";
                break;
                case "O":
                tipoLetra = "vocal";
                break;
                case "U":
                tipoLetra = "vocal";
                break;
                default:
                tipoLetra = "consonante";
                break;
            }
            System.out.println("la letra ingresada corresponde a una "+tipoLetra);
        }
        catch (Exception exc){
            System.out.println("ERROR: Debe ingresar una letra");
        }

        try{ //e: solicitar 3 nros. e imprimir si están en orden creciente o decreciente
            System.out.println("\nInciso E:\n");

            System.out.println("Ingrese el 1er. número: ");
            numero1 = Integer.valueOf(entrada.readLine());
            System.out.println("Ingrese el 2do. número: ");
            numero2 = Integer.valueOf(entrada.readLine());
            System.out.println("Ingrese el 3er. número: ");
            numero3 = Integer.valueOf(entrada.readLine());

            if((numero1<numero2)&&(numero2<numero3)){
                System.out.println("Orden creciente");
            }else if ((numero1>numero2)&&(numero2>numero3)){
                System.out.println("Orden decreciente");
            }else{
                System.out.println("ERROR no cumplen un orden en especifico");
            }
        }catch (Exception exc){
            System.out.println("ERROR: Debe ingresar un número entero");
        }
        System.out.println("\nFIN PROGRAMA!\n");
    }
}