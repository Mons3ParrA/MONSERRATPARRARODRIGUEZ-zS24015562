import java.util.Scanner;
public class DiezNum{
	public static void main(String[]args){
		Scanner leer = new Scanner(System.in); 
		
		int[] numeros = new int[9];
		
		for (int i=0; i<numeros.length; i++){
			System.out.print("Ingresa el número " + (i+1) + " que deceas almacenar: ");
			numeros[i] = leer.nextInt();
		}

		System.out.println("Numeros en orden inverso: ");
		for (int i=numeros.length - 1; i>=0; i--){
			System.out.println(numeros[i]);
		}	
	}
}