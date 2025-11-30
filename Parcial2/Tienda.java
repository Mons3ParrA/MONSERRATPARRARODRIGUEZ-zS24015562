import java.util.Scanner;
public class Tienda{
	public static void main(String[] args){
		Scanner leer = new Scanner(System.in);
		
		double ventatotal;
		double lun, mar, mie, jue, vie, sab, dom;
		double mayor;

		System.out.println("========Tienda DOÑA MARY=============");
		System.out.println("=====================================");
		System.out.print("Ingresa la venta de día Lunes: ");
		lun = leer.nextDouble();
		System.out.print("Ingresa la venta del día Martes: "); 
		mar = leer.nextDouble();
		System.out.print("Ingresa la venta del día Miércoles: ");
		mie = leer.nextDouble();
		System.out.print("Ingresa la venta del día Jueves: ");
		jue = leer.nextDouble();
		System.out.print("Ingresa la venta del día Viernes: ");
		vie = leer.nextDouble();
		System.out.print("Ingresa la venta del día Sábado: ");
		sab = leer.nextDouble();
		System.out.print("Ingresa la venta del día Domingo: ");
		dom = leer.nextDouble();
		
		ventatotal = (lun+mar+mie+jue+vie+sab+dom);
		System.out.println("La venta total de la semana fue de: " + ventatotal);
		
		
	}		
}