package EXAMENPARCIAL2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExamenProg02_a2253332381 {
	public static void MostrarMenu(String opciones[]) {
		System.out.println("=======================");
		System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
		int i;
		for (i = 0; i < 5; i++) {
			System.out.println((i + 1) + ". " + opciones[i]);
		}
	}
	public static int PedirOpcion(BufferedReader leer) throws IOException {
		int op = 0;
		int bien = 0;
		String texto;
		while (bien == 0) {
			System.out.print("Opcion: ");
			texto = leer.readLine();
			if (texto.trim().equals("")) {
				System.out.println("Error: esta vacio");
			} else {
				try {
					op = Integer.parseInt(texto.trim());
					if (op >= 1 && op <= 5) {
						bien = 1;
					} else {
						System.out.println("Error: numero no valido");
					}
				} catch (Exception e) {
					System.out.println("Error: escriba un numero");
				}
			}
		}
		return op;
	}
	public static void VerMensaje(int op) {
		if (op == 1) {
			System.out.println("Menu Productos");
		} else if (op == 2) {
			System.out.println("Menu Punto de Venta");
		} else if (op == 3) {
			System.out.println("Menu Inventario");
		} else if (op == 4) {
			System.out.println("Menu Ventas");
		} else if (op == 5) {
			System.out.println("Salida del Sistema");
		}
	}
	public static void main(String[] args) throws IOException {
		BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
		String[] opciones = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
		int op = 0;
		while (op != 5) {
			MostrarMenu(opciones);
			op = PedirOpcion(leer);
			VerMensaje(op);
		}
	}
}