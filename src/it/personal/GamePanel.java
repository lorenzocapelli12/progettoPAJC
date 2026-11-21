package it.personal;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable {

	double playerX = 284;
	double playerY = 618;
	int playerSize = 32;
	
	public GamePanel() {

		setPreferredSize(new Dimension(600, 700));
		setBackground(new Color (50, 55, 103));
		setFocusable(true);
		this.requestFocusInWindow(true);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(Color.red);
		g2.fillRect( (int) playerX, (int) playerY, (int) playerSize, (int) playerSize);

		
	}
	
	
	@Override
	public void run() {
		
		long frameDuration = 1_000_000_000 / 60; //ns
		long initialTime = System.nanoTime();
		
		while(true) {
			
			double delta = (System.nanoTime() - initialTime) / frameDuration;
						
			if( delta >= 1 ) {
				
				//update(); //per la fisica
				repaint();
				delta -= 1;
				
			}
			initialTime = System.nanoTime();			
		}
		
	}

}
