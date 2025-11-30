public class Ahorro{
	public static void main(String[]args){

		double ahorroMes = 500;
		double interes = 0.09;
		double acumulado = 0;
		
		for (int mes = 1; mes <=12; mes++){
			acumulado += ahorroMes;
			acumulado = acumulado + (acumulado * interes);
			
			System.out.println("Mes " + mes + " = Ahorro acumulado: $" + acumulado);
		}
	}
}
