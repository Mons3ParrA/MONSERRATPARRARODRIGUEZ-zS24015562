import java.util.Scanner;	
public class Nombress{
	public static void main(String[]args){
	Scanner leer = new Scanner(System.in);

		String[] nombres = {"Ana", "Luis", "Carlos", "Monserrat", "Liliana", "Soledad", "Sergio", "David", "Angel", "Rodrigo"};

			int i = 0; 
			
			while(i < nombres.length){
				System.out.println(nombres[i]);
				i++;
			}
	}			
}