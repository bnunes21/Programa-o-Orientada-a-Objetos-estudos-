package Exercicios;

public class eletrodomestico {
private String modelo;
private String fabricante;
private double consumoKwdia;
private int dias;


public eletrodomestico(String modelo, String fabricante, double consumoKwdia, int dias) {
	super();
	this.modelo = modelo;
	this.fabricante = fabricante;
	this.consumoKwdia = consumoKwdia;
	this.dias = dias;
	
}

public eletrodomestico() {
	super();
}

public String getModelo() {
	return modelo;
}

public void setModelo(String modelo) {
	this.modelo = modelo;
}

public String getFabricante() {
	return fabricante;
}

public void setFabricante(String fabricante) {
	this.fabricante = fabricante;
}

public double getConsumoKwdia() {
	return consumoKwdia;
}

public void setConsumoKwdia(double consumoKwdia) {
	this.consumoKwdia = consumoKwdia;
}

public double calculoMes() {
    return consumoKwdia *30;
}
public double calcularDia(int dias) {    
    return consumoKwdia * dias;
}
public double calcForno(double calculoMes ) {
	double calculo =  calculoMes*0.25;
	double valorReal = calculoMes+calculo;
	return valorReal;
}
}

