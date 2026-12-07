package it.personal.controller;

import javax.swing.Timer;

import it.personal.model.*;
import it.personal.view.*;

public class LocalController implements Controller {

	private final World world;
	private final GamePanel view;
	private final KeyHandler keyhandler;
	private final Timer timer = new Timer(16, e -> stepNext());
	private long last;
	
	
	public LocalController(World w, GamePanel p) {
		this.world = w;
		this.view = p;
		this.keyhandler = new KeyHandler(p);
		start();
	}
	
	@Override
	public void start() {
		last = System.nanoTime();
		timer.start();
	}

	@Override
	public void stop() {
		timer.stop();
	}

	
	private void stepNext() {
		long now = System.nanoTime();
		double dt = (now - last) / 1e9;
		last = now;
		world.applyCommands(keyhandler.commands());
		
		
		//world.stepNext(dt);
		//view.show(world.frame);
	}
}
