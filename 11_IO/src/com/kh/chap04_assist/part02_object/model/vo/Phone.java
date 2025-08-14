package com.kh.chap04_assist.part02_object.model.vo;

import java.io.Serializable;

public class Phone implements Serializable{ // 객체가 뚱뚱해서 좁은곳을 줄세워 지나가기 위해 직렬화를 해준것

	// 객체 자체를 입출력 하고자 한다면 직렬화 과정 필수
	
	private String name;
	private int price;
	
	
	public Phone() {}
	
	// alt + shift + s => 기본단축키
	
	// alt + shift + s + o 

	public Phone(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}
	
	// alt + shift + s + r
	// alt + a 를 누르면 전체 선택
	// alt + s를 누르면 generate 버튼 커서
	// 엔터 
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Phone [name=" + name + ", price=" + price + "]";
	}

	
	
}
