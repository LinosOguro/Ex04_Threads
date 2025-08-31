package controller;

import java.util.*;

public class CorridaController extends Thread {

	private static int pos = 0;
	private String nome;
	private int distTotal;
	private int saltoMax;
	private int distPer;
	private Random rd = new Random();

	public CorridaController(String nome, int distTotal, int saltoMax) {
		this.nome = nome;
		this.distTotal = distTotal;
		this.saltoMax = saltoMax;
	}

	public void run() {		
		while (distPer < distTotal) {
			int salto = rd.nextInt(saltoMax + 1);
			distPer += salto;

			if (distPer > distTotal) {
				distPer = distTotal;
			}

			System.out.println(nome + " saltou " + salto + " metros. Total: " + distPer + "m");

			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		synchronized (CorridaController.class) { // THE WHITE FLAG IS OUT. THIS IS THE FINAL LAP!
			pos++;
			System.out.println(">>> 🏁 " + nome + " CHEGOU! Posição: " + pos + "° lugar 🏁 <<<");
		}
	}
}
