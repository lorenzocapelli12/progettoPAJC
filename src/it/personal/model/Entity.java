package it.personal.model;

public abstract class Entity {

	Vec2 pos;
	Vec2 vel;
	Vec2 dim;
	

	public boolean update(double dt) {
		return false;
		//collisione tra hitbox
	}
	
}
