import java.util.Scanner;
public class CajeroAutomatico{
	public static void main(String[]args){
	Scanner leer = new Scanner(System.in);

	char opcion;
	double adeudo = 1000;
	char continuar = 's';
	
	while (continuar == 's' || continuar == 'S'){
	
	System.out.println("Cajero automático");
	System.out.println("==================");
	System.out.println("1. Consulta");
	System.out.println("2. Pago del mes");
	System.out.println("3. Pago de adeudo");
	System.out.println("4. Salir");

	System.out.println("Elige una opcion: ");	
	opcion = leer.next().charAt(0);
	
	switch (opcion){
		case '1':
			System.out.println("Tu adeudo actual es de: $" + adeudo);
			break;
		case '2':
			System.out.println("El pago del mes es de: $" + adeudo);
			System.out.println("Pago realizado.");
			break;
		case '3': 
			System.out.println("Tu adeudo pendiente es de: " + adeudo);
			System.out.println("Tu pago se ha realizado con exito.");
			break;
		case '4':
			System.out.println("¡Hasta pronto!");
			break;
		default:
			System.out.println("Opcion no valida.");
	}
	
	System.out.println("¿Deseas realizar otro servicio? (s/n): ");
	continuar = leer.next().charAt(0);
	
	}
	
	System.out.println("Gracias por usar el cajero. ¡Hasta pronto!");

	}
}