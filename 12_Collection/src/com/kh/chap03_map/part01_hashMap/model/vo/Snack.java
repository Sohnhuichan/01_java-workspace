package com.kh.chap03_map.part01_hashMap.model.vo;

public class Snack {
	private String flavor;
	private int Calory;
	
	
	public Snack() {}




	public String getFlavor() {
		return flavor;
	}


	public void setFlavor(String flavor) {
		this.flavor = flavor;
	}


	public int getCalory() {
		return Calory;
	}


	public void setCalory(int calory) {
		Calory = calory;
	}


	public Snack(String flavor, int calory) {
		super();
		this.flavor = flavor;
		Calory = calory;
	}
	@Override
	public String toString() {
		return "Snack [flavor=" + flavor + ", Calory=" + Calory + "]";
	}
}
