import java.util.Scanner;
public class TablasMultiplicacion{
	public static void main(String[]args){

		Scanner leer = new Scanner(System.in);
		System.out.println("Elige la tabla de multiplicar que deseas observar: ");
		int n = leer.nextInt();

		System.out.println("Tabla de multiplicación del número" + n + ":");

		for(int i=1; i<=10; i++){
			System.out.println(n + "*" + i + "=" + (n * i));
		}
		leer.close();
	}	
}