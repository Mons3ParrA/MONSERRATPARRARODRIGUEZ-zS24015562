import java.util.Scanner;
public class BuscarNumero{
	public static void main(String[]args){	
		Scanner leer = new Scanner(System.in);
		
		int[] numeros = new int[8];

		for (int i=0; i<numeros.length; i++){
			System.out.print("Ingresa el numero " + (i+1) + ": ");
			numeros[i] = leer.nextInt();
		}

		System.out.print("Ingresa el numero que deseas buscar: ");
		int buscar = leer.nextInt();
		
		boolean encontrado = false;

		for (int i=0; i<numeros.length; i++){		
			if (numeros[i] == buscar){
				encontrado = true;
				break;
			}
		}
	
		if (encontrado) {
			System.out.println("El numero " + buscar + " SI existe.");
		} else {
			System.out.println("El numero " + buscar + " NO existe.");
		}
	}
}