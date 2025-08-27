package Exercicios;

public class fornoEletrico extends eletrodomestico{
	
	private int litros;

	public fornoEletrico(String modelo, String fabricante, double consumoKwdia, int dias, int litros) {
		super(modelo, fabricante, consumoKwdia, dias);
		this.litros = litros;
	}
	public fornoEletrico() {
		super();
	}
	public fornoEletrico(String modelo, String fabricante, double consumoKwdia, int dias) {
		super(modelo, fabricante, consumoKwdia, dias);
		// TODO Auto-generated constructor stub
	}
	public int getLitros() {
		return litros;
	}
	public void setLitros(int litros) {
		this.litros = litros;
	}
		

}
