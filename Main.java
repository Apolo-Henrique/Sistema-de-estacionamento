package aula11;

public class Main {

	public static void main(String[] args) {
		Carro carro = new Carro();
		Moto moto = new Moto();
		
		
		carro.setPlaca("ABC0D12");
		carro.setCor("Preto");
		carro.setModelo("Creta");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:20");
		//ficou estacionada por 7 horas
		carro.calcularPreco(7);
		
		
		moto.setPlaca("APO0K77");
		moto.setCor("Vermelha");
		moto.setModelo("F800");
		moto.setHorarioEntrada("19:19");
		// ficou estacionada por 7 horas
		moto.calcularPreco(7);
		
		
	}



}


