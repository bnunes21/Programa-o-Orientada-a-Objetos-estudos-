package Exercicios;

public class microOndas extends eletrodomestico {

	private int litros;
	
		public microOndas(String modelo, String fabricante, int litros, double consumoKwdia, int dias) {
		super(modelo, fabricante, consumoKwdia, dias);
		
		this.litros = litros;
	}
	public microOndas() {
		super();
		}


	public int getLitros() {
		return litros;
	}

	public void setLitros(int litros) {
		this.litros = litros;
	}

}

