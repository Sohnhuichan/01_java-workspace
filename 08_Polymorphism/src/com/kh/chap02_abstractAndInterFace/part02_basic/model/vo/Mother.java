package com.kh.chap02_abstractAndInterFace.part02_basic.model.vo;

public class Mother extends Person {
	
	private String babyBirth; // 아이의 탄생  출산|입양
		
	public Mother() {}
	
	public Mother (String name, double weight, int health, String babyBirth) {
			super(name, weight, health);
			this.babyBirth = babyBirth;
	}
	
	public String getBabyBirth() {
		return babyBirth;
	}
	
	public void setBabyBirth(String babyBirth) {
		this.babyBirth = babyBirth;
	}
	
	@Override
	public void eat() {
		// TODO Auto-generated method stub
	super.setWeight(super.getWeight() + 10);
		// 건강도 10 감소
	super.setHealth(super.getHealth() - 10);
}
	
	@Override
	public void sleep() {
		// 잠자면 건강도 20 증가
		super.setHealth(super.getHealth() + 20);
		
	}
	
	public String toString() {
		return super.toString() + ", babyBirth : " + babyBirth;
	}
}
