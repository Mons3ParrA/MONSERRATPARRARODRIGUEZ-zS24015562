import java.util.Scanner;
public class CajeroAutomaticoo{
	public static void main(String[]args){	
		Scanner leer = new Scanner(System.in);

		double saldo = 5000;
		char continuar = 's';
		while (continuar == 's' || continuar == 'S'){
		
		System.out.println("Cajero Automático"); 	
		System.out.println("=================");	
		System.out.println("Ingresa tu nombre: ");
		String nombre = leer.nextLine();

		System.out.println("Tu saldo disponible es de: $5000.00.");
		System.out.println("Ingresa el monto que deseas retirar.");
		int retiro = leer.nextInt();
		
		if (retiro > saldo){
			System.out.println("No tienes saldo suficiente.");
		} else {
			saldo -= retiro;
			System.out.println("Retiro exitoso.");
			System.out.println("Tu nuevo saldo es de: $" + saldo);
		}
		System.out.println("¿Deseas realizar otro retiro? (s/n): ");
		continuar = leer.next().charAt(0);
		leer.nextLine();		
		}
		System.out.println("Gracias por usar el cajero. ¡Hasta pronto!.");
	}
}