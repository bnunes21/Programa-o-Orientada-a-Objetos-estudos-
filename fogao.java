package Exercicios;

public class fogao extends eletrodomestico  {
	
	private int qtdeBocas;
	
	public fogao(String modelo, String fabricante, int qtdeBocas, double consumoKwdia, int dias) {
		super(modelo, fabricante, consumoKwdia, dias);
	
		this.qtdeBocas = qtdeBocas;
	}
	public fogao() {
		super();
	}

	public int getQtdeBocas() {
		return qtdeBocas;
	}

	public void setQtdeBocas(int qtdeBocas) {
		this.qtdeBocas = qtdeBocas;
	}
	

}
