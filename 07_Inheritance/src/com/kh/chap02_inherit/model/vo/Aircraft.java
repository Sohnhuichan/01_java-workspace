package com.kh.chap02_inherit.model.vo;

public class Aircraft extends Vehicle {
	private int wheel;
	private int wing;

	public Aircraft() {
	}

	public Aircraft(String name, double mileage, String kind, int wheel, int wing) {
		super(name, mileage, kind);

		this.wheel = wheel;
		this.wing = wing;
	}

	public int getWheel() {
		return wheel;
	}

	public void setWheel(int wheel) {
		this.wheel = wheel;
	}

	public int getWing() {
		return wing;
	}

	public void setWing(int wing) {
		this.wing = wing;
	}
	public String information() {
		return super.information() + ", wheel : " + wheel + ", wing : " + wing; 
	}
	@Override
	public void howToMove() {
		System.out.println("날개를 통해 양력으로 움직인다.");
	}
}
