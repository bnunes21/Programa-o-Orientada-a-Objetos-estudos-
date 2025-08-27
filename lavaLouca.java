package Exercicios;

public class lavaLouca extends eletrodomestico {
	
	private int litros;
	public lavaLouca(String modelo, String fabricante, int litros, double consumoKwdia, int dias) {
		super(modelo, fabricante, consumoKwdia, dias);
		
		this.litros = litros;
	}
	public lavaLouca() {
		super();
			}
	public int getLitros() {
		return litros;
	}
	public void setLitros(int litros) {
		this.litros = litros;
	}
	
	
}
