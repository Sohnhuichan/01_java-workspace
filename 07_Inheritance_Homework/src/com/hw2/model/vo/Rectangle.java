package com.hw2.model.vo;

public class Rectangle extends Point {
	private int width;
	private int height;

	public Rectangle() {
	}

	public Rectangle(int x, int y, int width, int height) {
		super(x, y);

		this.width = width;
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;

	}

	public int getheight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public void draw() {
		// 면적 : 너비 * 높이
		System.out.println(super.toString() + ", Area : " + (getWidth() * getheight()));
		// 둘레 : 2 * ( get )
		System.out.println(super.toString() + ", Perimeter : " + (2 * (getWidth() + getheight())));
	}
}
