/*En el programa se le solicita al usuario que ingrese ya se piedra papel o tijera 
 * pasa por un switch para comparar los resultados donde con los condicionales 
 * usando la funcion equal compara el case de la primera entrada con la segunda y 
 * en la salida muestra quien es el que hano  
 * */
package com.generation;

//Agregar la liberia de java util
import java.util.Scanner;

public class Codigo4 {
	//Se agrega el main 
	public static void main(String[] args) {

		Scanner s = new Scanner(System.in); // Se pone la inicializacion de scanner

		System.out.print("Turno del jugador 1 (introduzca piedra, papel o tijeras): ");
		String j1 = s.nextLine();

		// Modifique el print para que dijera jugador 2
		System.out.print("Turno del jugador 2 (introduzca piedra, papel o tijeras): ");
		// Scanner s2 = new Scanner(); no es necesario
		String j2 = s.nextLine();

		// Agrege el parentesis en (j2)
		if (j1 == (j2)) {
			System.out.println("Empate");
		} else {
			int g = 2;
			switch (j1) {
			case "piedra":
				// se cambiaron los == por equals
				if (j2.equals("tijeras")) {
					g = 1;
				}
				break; // Se agregan los break

			case "papel":
				// Se cambio == por equals
				if (j2.equals("piedra")) {
					g = 1;
				} // Se agrega la llave faltante
				break; // se agrega el break

			case "tijera":
				if (j2.equals("papel")) {
					g = 1;
				}
				break;
			default:
			}
			System.out.println("Gana el jugador " + g);
		} // else
	}// main

}// cierre de la clase aqui