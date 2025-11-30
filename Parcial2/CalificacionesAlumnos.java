import java.util.Scanner;
public class CalificacionesAlumnos{
	public static void main(String[]args){
	Scanner leer = new Scanner(System.in);

		int aprobados = 0;
		int reprobados = 0;
		double calificación;
		double suma = 0;
	
		for (int i = 1; i<=5; i++){
			System.out.println("Ingresa la calificación del alumno: " + i + ": ");
			calificación = leer.nextDouble();
			
			suma += calificación;

			if (calificación >= 6){
				aprobados++;
			} else {
				reprobados++;
			}
		}
		double promedio = suma/5;
		System.out.println("-----Resultados-----");
		System.out.println("Aprobados: " + aprobados);
		System.out.println("Reprobados: " + reprobados);
		System.out.println("Promedio del grupo: " + promedio);
	}
}