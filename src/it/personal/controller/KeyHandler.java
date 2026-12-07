package it.personal.controller;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

import javax.swing.JComponent;

import it.personal.model.Commands;

public class KeyHandler{
	

	private final Set<Integer> pressed = new HashSet<>();
	
	public KeyHandler(JComponent c) {
		
		c.setFocusable(true);
		c.addKeyListener(new KeyAdapter() {
			
			@Override public void keyPressed(KeyEvent e) { pressed.add(e.getKeyCode()); }
			@Override public void keyReleased(KeyEvent e) { pressed.remove(e.getKeyCode()); }
			
		});
		
		c.addFocusListener(new FocusAdapter() {
			@Override public void focusLost(FocusEvent e) { pressed.clear(); } //impedisce i tasti "incastrati" quando rimane premuto e chiudi la finestra
		});
		
	}
	
	private boolean isPressed(int... keys) {
		for(int k: keys) 
			if(pressed.contains(k))
				return true;
		return false;
	}
	
	public Commands commands() {
	    double dirX = 0;
	    if (isPressed(KeyEvent.VK_LEFT, KeyEvent.VK_A)) dirX -= 1;
	    if (isPressed(KeyEvent.VK_RIGHT, KeyEvent.VK_D)) dirX += 1;

	    boolean jump = isPressed(KeyEvent.VK_UP, KeyEvent.VK_W, KeyEvent.VK_SPACE);

	    return new Commands(dirX, jump);
	}
}
