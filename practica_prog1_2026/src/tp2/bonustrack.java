package tp2;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class bonustrack {
	public static void main (String [] args) {
		boolean terminar = false;
    // Se definen las herramientas de trabajo.
		
		char option; // Valor de entrada de opciones. Valores válidos son 1, 2, 3 y 4.
		Integer numpacientes, contadorpac, edad, contadorpres, mujeres, varones, edadM, edadV, obrasocial; //Datos que debe entrar el usuario en cada opción de trabajo.
		Integer contador78 = 0; // Contador auxiliar para contabilizar pacientes mayores a 78 años
		Integer prestadores = 0; // Cantidad de prestadores. A calcular.
		Integer pacatendidos = 0; // Cantidad de pacientes atendidos por cada prestador.
		Integer prestadores10 = 0; //Cantidad de prestadores que atendió más de 10 pacientes. A calcular.
		Integer contadorm = 0; //Cantidad de de pacientes mujeres atendidas. A calcular.
		Integer contadorv = 0; // Contador auxiliar para número de pacientes varones atendidos. A calcular.
		Integer contadorOS = 0; // Contador auxiliar para pacientes que cuentan con Obra Social. A calcular.
		float promedadM = 0; // Variable auxiliar para cálculo de promedio de edad de pacientes mujeres.
		float sumaM = 0; // Variable auxiliar para suma de pacientes mujeres.
		float promedadV = 0; // Variable auxiliar para cálculo de promedio de edad de pacientes varones.
		float sumaV = 0; // Variable auxiliar para suma de pacientes varones.
		
				
    // Entrar por pantalla la opción de trabajo que se solicita.
	
	while (!terminar) //Mientras terminar sea verdadera, ejecutar el programa.
	try {
		System.out.println("Este programa calcula información sobre diversas variables analizadas en la Clínica Dolores");
		BufferedReader entrada= new BufferedReader (new InputStreamReader(System.in)); 
		System.out.println("Ingresar Opción deseada para trabajar [1,2,3,4 - 0 para EXIT]");
		option = entrada.readLine().charAt(0);
		System.out.println("La opción ingresada para trabajar es " + option);
	
	switch (option) {
	
	case '1': {
		
    // Se realiza la opción 1.
    // Informar cantidad de pacientes atendidos y calcular cuántos son mayores de 78 años.		
		
		System.out.println("Ingresar Número de Pacientes atendidos. El número ingresado no debe ser mayor a 15");
		numpacientes = Integer.valueOf(entrada.readLine());
		
		for (contadorpac = 1; contadorpac <= numpacientes; contadorpac++) {	
			System.out.println("Ingresar Edad Paciente");
			edad = Integer.valueOf(entrada.readLine());
			if (edad > 78){
				contador78 = contador78 + 1;
			}
			else{
				
			}
		}
		System.out.println("La cantidad de pacientes atendidos mayores a 78 años es " + contador78);
		terminar = true;
		break;
		}
	
    // Se realiza la opción 2.	
    // Informar cantidad de prestadores y calcular la cantidad de prestadores que han atendido más de 10 pacientes en últimos 2 días
		
	case ('2'):	{
		System.out.println("Ingresar Número de Prestadores que tiene la Clínica. El número ingresado no debe ser mayor a 10");
		prestadores = Integer.valueOf(entrada.readLine());
		
		for (contadorpres = 1; contadorpres <= prestadores; contadorpres++) {	
			System.out.println("Ingresar Cantidad de pacientes atendidos en los últimos 2 días por cada prestador");
			pacatendidos = Integer.valueOf(entrada.readLine());
			if (pacatendidos > 10){
				prestadores10 = prestadores10 + 1;
			}
			else{
				
			}
		}
		System.out.println("La cantidad de prestadores que han atendido a más de 10 pacientes en los últimos 2 días es " + prestadores10);	
		terminar = true;
		break;
		}
		
    // Se realiza la opción 3.
    // Ingresar la cantidad de pacientes de cada sexo y calcular el promedio de edades de cada grupo. 
	
	case ('3'):	{

    //Se calcula el promedio de edad de las mujeres atendidas.		
		System.out.println("Ingresar Número de Pacientes Mujeres atendidas");
		mujeres = Integer.valueOf(entrada.readLine());
		
		for (contadorm = 1; contadorm <= mujeres; contadorm++) {	
			System.out.println("Ingresar Edad de paciente femenina atendida");
			edadM = Integer.valueOf(entrada.readLine());
			sumaM = sumaM + edadM;
		
		}
    //Se realiza cálculo del promedio para las mujeres.
		promedadM = sumaM/mujeres;
		
		System.out.println("La cantidad de mujeres atendidas es " + mujeres + ". El promedio de edad es de " + promedadM + " años.");	

    //Se calcula el promedio de edad de los varones atendidos.	
		System.out.println("Ingresar Número de Varones atendidos");
		varones = Integer.valueOf(entrada.readLine());
		
		for (contadorv = 1; contadorv <= varones; contadorv++) {	
			System.out.println("Ingresar Edad de paciente masculino atendido");
			edadV = Integer.valueOf(entrada.readLine());
			sumaV = sumaV + edadV;
		
		}
    //Se realiza cálculo del promedio para los varones atendidos.
		promedadV = sumaV/varones;
		
		System.out.println("La cantidad de hombres atendidos es " + varones + ". El promedio de edad es de " + promedadV + " años.");	
		terminar = true;
		break;
		
		}
	
    // Se realiza la opción 4.
    // Ingresar cantidad de Pacientes y verificar cuantos tienen Obra Social.
	
	case ('4'):	{
		
    // Se calcula el número de pacientes con Obra Social.
    // Se usa la variable numpacientes como en la opción 1 para almacenar la entrada de número de pacientes.
		System.out.println("Ingresar Número de Pacientes atendidos. El número ingresado no debe ser mayor a 15");
		numpacientes = Integer.valueOf(entrada.readLine());		
		
		for (contadorpac = 1; contadorpac <= numpacientes; contadorpac++) {	
			System.out.println("Ingresar si el paciente tiene Obra Social. Utilizar para Verdadero un 1 y para Falso un 0");
			obrasocial = Integer.valueOf(entrada.readLine());
			if (obrasocial == 1){
				contadorOS = contadorOS + 1;
			}
			else{
				
			}
		}
		System.out.println("La cantidad de pacientes que tienen Obra Social es " + contadorOS);	
		terminar = true;
		break;
		}
	
	case ('0'): {
		System.out.println("Terminar el programa");
		terminar = true;
	}
		
    //Acá finalizan las opciones válidas.
			
		default: 
			System.out.println("No es una opción válida");
	}

	}
	
	catch (Exception exc) {
			System.out.println("Error en la entrada de datos");
	
	}	
			
}
}