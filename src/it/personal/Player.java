package it.personal;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Player {
	
	GamePanel panel;
	int playerX;
	int playerY;
	int height = 20;
	int width = 10;
	Rectangle hitbox;
	
	public Player (int playerX, int playerY, GamePanel panel) {
		this.playerX = playerX;
		this.playerY = playerY;
		this.panel = panel;
		this.hitbox = new Rectangle(playerX, playerY, width, height);
	}
	
	protected void draw(Graphics2D g2) {

		g2.setColor(Color.black);
		g2.fillRect(playerX, playerX, width, height);
	}
	
	protected void setPosition() {
		
		
		//spostare hitbox
	}

}
