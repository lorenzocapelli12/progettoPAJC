package it.personal.model;

public record Vec2(double x, double y) {
	
	public static final Vec2 ZERO = new Vec2(0, 0); 
	
	public Vec2 add(Vec2 v) { return new Vec2(x+v.x, y+v.y); }
	public Vec2 subtract(Vec2 v) { return new Vec2(x-v.x, y-v.y); }
	public Vec2 multiply(double k) { return new Vec2(x*k, y*k); }
	public double scalar(Vec2 v) { return (x*v.x + y*v.y); }

	public double norm() { return Math.hypot(x, y); }
	
	public Vec2 rotated(double a) {
		double c = Math.cos(a), s = Math.sin(a);
		return new Vec2(x*c - y*s, x*s + y*c);
	}
	
	public static Vec2 polar(double norm, double angle) {
		return new Vec2(norm * Math.cos(angle), norm * Math.sin(angle));
	}
	
}
