package Exercicios;

public class Geladeira extends eletrodomestico {


private int litros;


public Geladeira(String modelo, String fabricante, int litros, double consumoKwdia,int dias) {
	super(modelo, fabricante, consumoKwdia, dias);
	
	this.litros = litros;
}

public Geladeira() {
	super();
}
public int getLitros() {
	return litros;
}

public void setLitros(int litros) {
	this.litros = litros;
}


}
