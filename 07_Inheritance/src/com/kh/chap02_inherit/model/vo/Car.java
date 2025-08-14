package com.kh.chap02_inherit.model.vo;

public class Car extends Vehicle {

	private int wheel;

	public Car() {
	}

	public Car(String name, double mileage, String kind, int wheel) {

		super(name, mileage, kind);

		this.wheel = wheel;

	}

	public int getWheel() {
		return wheel;
	}

	public void setWheel(int wheel) {
		this.wheel = wheel;
	}

	public String information() {
		return super.information() + ", wheel : " + wheel;
	}
	@Override
	public void howToMove() {
		System.out.println("바퀴를 굴려 움직인다.");
	}
}
