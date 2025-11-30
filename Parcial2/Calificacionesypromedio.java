import java.util.Scanner;
public class Calificacionesypromedio{
	public static void main(String[]args){
		Scanner leer = new Scanner(System.in);
		
		double[] calificaciones = new double[6];
		double suma = 0;
	
		for (int i=0; i<calificaciones.length; i++){
			System.out.print("Ingresa la calificación del estudiante " + (i+1) + ": ");
			calificaciones[i] = leer.nextDouble();
			suma += calificaciones[i];
		}

		double promedio = suma/calificaciones.length;
	
		System.out.println("Calificaciones: ");
		for (int i=0; i<calificaciones.length; i++){
			System.out.println("Estudiante " + (i+1) + ": " + calificaciones[i]);
		}
		
		System.out.println("Promedio general del grupo: " + promedio);
	}
}