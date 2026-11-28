package it.personal;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;

import it.personal.view.GamePanel;

public class Main {

	private JFrame frame;
	private GamePanel pnl;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main window = new Main();
					window.frame.setVisible(true);
					new Thread(window.pnl).start();
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Main() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		pnl = new GamePanel();
		frame.setContentPane(pnl);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setTitle("Icy Tower");
		
			
		
	}

}

