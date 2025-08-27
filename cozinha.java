package Exercicios;

import java.util.Scanner;

public class cozinha {

	public static void main(String[] args) {
			Scanner scanner = new Scanner (System.in);
		
		eletrodomestico[] listaEletros= new eletrodomestico[4];
		for(int i=0; i<listaEletros.length; i++) {
		System.out.print("Informe o modelo do eletrodomestico "+i+ " : ");
		String modelo= scanner.nextLine();
		System.out.print("Informe o consumo diario do eletrodomestico : "+i+ " : ");
		double consumoKwdia= scanner.nextDouble();
		scanner.nextLine();
		
	eletrodomestico eletro = new eletrodomestico ();
	eletro.setConsumoKwdia(consumoKwdia);
	eletro.setModelo(modelo);
	listaEletros[i]=eletro;
	System.out.println();
	}
		
		System.out.print("Informe o consumo diario do Forno Elétrico : ");
		double consumoKwdia= scanner.nextDouble();
		
		eletrodomestico forno = new eletrodomestico();
		forno.setModelo("Forno eletrico");
		forno.setConsumoKwdia(consumoKwdia);
		
		double consumoFornoMes =forno.calculoMes();
		double consumoFornoTotal=forno.calcForno(consumoFornoMes);
		
		double total=0;
		for (int i=0; i<listaEletros.length; i++) {
			 total +=listaEletros[i].calculoMes();
		}
		double calcTodos= total+consumoFornoTotal;
		for (int i=0; i<listaEletros.length; i++) {	
		System.out.println("O total do eletro " +listaEletros[i].getModelo()+" foi de "+listaEletros[i].calculoMes());
			
		}
		System.out.println("O consumo do forno foi de : " +consumoFornoTotal );
		System.out.println("O total da cozinha foi de : " + calcTodos);
		
		System.out.println(" ------------------------------------------------------------------");
		
		double totalNova =0;
			for(int i=0; i<listaEletros.length; i++) {
			double consumo = listaEletros[i].calcularDia(10);
			totalNova+=consumo;
					}
			double consumoBruto =forno.calcularDia(10);
			double consumoForno10 = forno.calcForno(consumoBruto);
			double calcTodoss = consumoForno10+totalNova;
			
		System.out.println(" Calculo total de consumo em 10 dias foi de " + calcTodoss);
}

}
	

