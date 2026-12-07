package it.personal.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import it.personal.view.GamePanel;

public class Player extends Entity {
	
	GamePanel panel;
	int playerX;
	int playerY;
	int height = 20;
	int width = 10;
	Rectangle hitbox;
	
	public Player (int playerX, int playerY) {
		this.playerX = playerX;
		this.playerY = playerY;
		this.panel = panel;
		this.hitbox = new Rectangle(playerX, playerY, width, height);
	}
	
	public void draw(Graphics2D g2) {

		g2.setColor(Color.black);
		g2.fillRect(playerX, playerX, width, height);
	}
	
	protected void setPosition() {
		
		
		//spostare hitbox
	}
	
	private Commands commands = Commands.immobile;
	public void applyCommands(Commands commands) {
		this.commands = commands;
	}

}
