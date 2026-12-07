package it.personal.model;

public record Commands(double dirx, boolean jump) {
	
	public static final Commands immobile = new Commands(0, false);
	
	public Commands{
		dirx = Math.max(Math.min(dirx, 1), -1);  //limita per forza i valori tra -1 e 1
	}


}
