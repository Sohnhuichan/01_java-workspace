package com.hw2.model.vo;

public class Circle extends Point {
	private int radius;
	
	public Circle() {}
	public Circle(int x, int y, int radius) {
		super(x, y);
		this.radius = radius;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public void setRadius(int radius) {
		this.radius = radius;
	}
	public void draw() {
		// 면적 : PI * 반지름 * 반지름
		System.out.println(super.toString() + ", Area : " + + Math.round((Math.PI * getRadius() * getRadius())));
		// 둘레 : PI * 반지름 * 2
		System.out.println(super.toString()  + ", Perimeter : " + Math.round((Math.PI * 2 * getRadius())));
	}
}
