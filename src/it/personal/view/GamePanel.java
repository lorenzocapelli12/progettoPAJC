package it.personal.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

import it.personal.model.Player;

public class GamePanel extends JPanel {

	Player player;
	
	public GamePanel() {

		setPreferredSize(new Dimension(800, 600));
		setBackground(new Color (65, 91, 133));
		player = new Player (200, 200);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		player.draw(g2);
	}

}
