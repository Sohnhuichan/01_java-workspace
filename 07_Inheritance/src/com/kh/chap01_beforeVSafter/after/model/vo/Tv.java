package com.kh.chap01_beforeVSafter.after.model.vo;

public class Tv extends Product{
	
	private int inch;
	
	public Tv() {}
	
	public Tv(String brand, String pCode, String pName, int price, int inch) {
		
		super(brand, pCode, pName, price);
		this.inch = inch;
	}
	
	public int getInch() {
		return inch;
	}
	
	public void setInch(int inch) {
		this.inch = inch;
	}
	
	public String information() { // 오버라이딩 이름 무조건 같아야함
		return super.information() + ",i inch : " + inch;
	}
}
