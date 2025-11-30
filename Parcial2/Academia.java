import java.util.Scanner;
public class Academia{
	public static void main(String[] args){
		Scanner leer = new Scanner(System.in);
		
		int matriz[][] = new int[3][4];
		int nivel, idioma; 

		System.out.println("===Registro de 12 estudiantes===");
		for (int i=1; i<=12; i++){
			System.out.println("Estudiante " + i);

			do {
				System.out.print("Ingresa el nivel (0 = Básico, 1 = Medio, 2 = Perfeccionamiento): ");
				nivel = leer.nextInt();
				} while (nivel < 0 || nivel > 2);
			do{
				System.out.print("Ingresa el idioma (0 = Ingles, 1 = Frances, 2 = Aleman, 3 = Ruso): ");
				idioma = leer.nextInt();
			} while (idioma < 0 || idioma > 3);
		
			matriz[nivel][idioma]++;
		}

			System.out.println("----Matriz Final (Niveles | Idiomas----");
			for (int i=0; i<3; i++){
				System.out.print("Nivel " + i + ": ");
				for (int j=0; j<4; j++){
					System.out.print(matriz[i][j] + " ");
				}
			}
	}		
} 