import java.util.Scanner;
public class SueldosEmpleados {
   	public static void main(String[] args) {
        	Scanner leer = new Scanner(System.in);

       		String nombres[] = new String[4];
        	double sueldos[][] = new double[4][3]; 
        	double acumulado[] = new double[4];

        	System.out.println("---- CARGA DE INFORMACIÓN ----");
        	for (int i = 0; i < 4; i++) {
            		System.out.print("Ingresa el nombre del empleado " + (i + 1) + ": ");
            		nombres[i] = leer.nextLine();

            	System.out.println("Ingresa sus ingresos de los últimos 3 meses:");

            	for (int j = 0; j < 3; j++) {
                	System.out.print("Mes " + (j + 1) + ": ");
                	sueldos[i][j] = leer.nextDouble();
            	}

           	leer.nextLine();
        	}

        
        	for (int i = 0; i < 4; i++) {
            	double suma = 0;
            		for (int j = 0; j < 3; j++) {
                		suma += sueldos[i][j];
            		}
            	acumulado[i] = suma;
        	}

        
        	double totalPagado = 0;
        	for (int i = 0; i < 4; i++) {
            	totalPagado += acumulado[i];
        	}

        
        	double mayor = acumulado[0];
        	String nombreMayor = nombres[0];

        	for (int i = 1; i < 4; i++) {
            		if (acumulado[i] > mayor) {
                		mayor = acumulado[i];
                		nombreMayor = nombres[i];
           		}
        	}

        	System.out.println("=== RESULTADOS ===");

        	System.out.println("Ingresos acumulados por empleado:");
        	for (int i = 0; i < 4; i++) {
            		System.out.println(nombres[i] + ": $" + acumulado[i]);
        	}

        	System.out.println("Total pagado en sueldos en los últimos 3 meses: $" + totalPagado);

        	System.out.println("Empleado con mayor ingreso acumulado:");
        	System.out.println(nombreMayor + " con $" + mayor);
    	}
}