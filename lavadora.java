package Exercicios;

public class lavadora extends eletrodomestico {

	
	private int quilos;
	
	public lavadora(String modelo, String fabricante, int quilos, double consumoKwdia, int dias) {
		super(modelo, fabricante, consumoKwdia, dias);
		this.quilos = quilos;
	}
	public lavadora() {
		super();
	}
	public int getQuilos() {
		return quilos;
	}
	public void setQuilos(int quilos) {
		this.quilos = quilos;
	}
	
	
}
