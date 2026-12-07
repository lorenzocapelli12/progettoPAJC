package it.personal.model;

public class World {
	
	private final double width, height;
	private final Player player;
	private int nextId;
	
	public World(double width, double height) {
		this.width = width;
		this.height = height;
		this.player = new Player(1, 2); //DA SISTEMARE
	}
	
	public void applyCommands(Commands commands) {
		player.applyCommands(commands);
	}

}
