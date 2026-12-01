package EXAMENPARCIAL2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExamenProg01_a2253332381 {
	public static void main(String[] args) throws IOException {
		BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
		String[][] Productos = new String[10][4];
		int i;
		for (i = 0; i < 10; i++) {
			System.out.println("Producto " + (i + 1));
			System.out.print("Codigo: ");
			Productos[i][0] = leer.readLine();
			System.out.print("Nombre: ");
			Productos[i][1] = leer.readLine();
			System.out.print("Precio: ");
			Productos[i][2] = leer.readLine();
			System.out.print("Cantidad: ");
			Productos[i][3] = leer.readLine();
		}
		int total = 0;
		int cont = 0;
		int mayor = Integer.parseInt(Productos[0][3]);
		String cod = Productos[0][0];
		int num;
		for (i = 0; i < 10; i++) {
			num = Integer.parseInt(Productos[i][3]);
			total = total + num;
			if (num == 0) {
				cont = cont + 1;
			}
			if (num > mayor) {
				mayor = num;
				cod = Productos[i][0];
			}
		}
		System.out.println("Stock Total = " + total);
		System.out.println("Productos Agotados = " + cont);
		System.out.println("Mayor Stock = " + mayor);
		System.out.println("Codigo Mayor Stock = " + cod);
	}
}