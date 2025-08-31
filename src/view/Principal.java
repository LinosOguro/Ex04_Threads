package view;

import controller.CorridaController;

public class Principal {

	public static void main(String[] args) {
		int distCorrida = 50;
		int saltoMax = 5;
		
		System.out.println("GENTLEMAN, START YOUR ENGINES!");
		
		for (int i = 0; i < 5; i++) {
			CorridaController t = new CorridaController("Sapo " + (i + 1), distCorrida, saltoMax);
			t.start();
		}
		
	}

}
