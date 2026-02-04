package com.prueba.config;
import java.util.Arrays;
import java.util.Scanner;
public class OrdenarArregloDesk {
	


		public void OrdenarArreglo() {

			Scanner scanner = new Scanner(System.in);

	   
	        System.out.print("Ingrese la cantidad de números: ");
	        int n = scanner.nextInt();

	        int[] numeros = new int[n];

	   
	        System.out.println("Ingrese los números:");
	        for (int i = 0; i < n; i++) {
	            numeros[i] = scanner.nextInt();
	        }

	        System.out.println("Seleccione la manera en que lo quiere ordenar : ");
	        
	        System.out.print("Ingrese 1 para ordenar de mayor a menot: ");
	        System.out.print("Ingrese 2 para ordenar de menor a mayor : ");
	        int orden = scanner.nextInt();
	        
	        switch(orden){
	        	
	        case 1:
	        // Ordenamiento burbuja de mayor a menor
	        for (int i = 0; i < n - 1; i++) {
	            for (int j = 0; j < n - 1 - i; j++) {
	                if (numeros[j] < numeros[j + 1]) { // Intercambiar si el actual es menor que el siguiente
	                    int temp = numeros[j];
	                    numeros[j] = numeros[j + 1];
	                    numeros[j + 1] = temp;
	                }
	            }
	        }
	        // Mostrar el arreglo ordenado
	        System.out.println("Arreglo ordenado de mayor a menor:");
	        for (int num : numeros) {
	            System.out.print(num + " ");
	        }
	        break;
	        case 2:
	        // Ordenamiento burbuja de   menor a mayor
	        for (int i = 0; i < n - 1; i++) {
	            for (int j = 0; j < n - 1 - i; j++) {
	                if (numeros[j] > numeros[j + 1]) { // Intercambiar si el actual es menor que el siguiente
	                    int temp = numeros[j];
	                    numeros[j] = numeros[j + 1];
	                    numeros[j + 1] = temp;
	                }
	            }
	        }
	        System.out.println("Arreglo ordenado de  menor a mayor:");
	        for (int num2 : numeros) {
	            System.out.print(num2 + " ");
	        }
	        break;
	        }
	       
	        scanner.close();
	    
	}

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OrdenarArregloDesk d = new OrdenarArregloDesk();
	d.OrdenarArreglo();
	}

}
