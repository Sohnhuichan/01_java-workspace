package com.kh.chap01_poly.part02_electronic.controller;

import com.kh.chap01_poly.part02_electronic.model.vo.Desktop;
import com.kh.chap01_poly.part02_electronic.model.vo.Laptop;
import com.kh.chap01_poly.part02_electronic.model.vo.Tablet;

public class ElectronicShop1 {

	// 용산 전자상가에 있는 가게
	// private int a;
	private Desktop desk; // 내가만든 자료형
	private Laptop lap;
	private Tablet tab;
	// 이건 실제로 객체 생성이 된건 아님
	// desk, note, tab => 주소값이 들어가 있어야한다.

	// 반환값을 모르겠으면 일단 void로 만들자
	public void insert(Desktop d) { // Desktop d = new Desktop("Apple", "iMac", 23000000, "M4");
		this.desk = d;
	}
	// 내가 넘겨받은 데스크탑 객체를 위에 private Desktop Desk; 필드인 desk 에 넣는다.
	public void insert(Laptop l) {  // Laptop l = new Laptop("Apple", "MacBook", 27900000, 2) new Laptop("Apple", "MacBook", 27900000, 2)
		this.lap = l;		
	}
	// 내가 넘겨받은 랍탑 객체를 위에 private Laptop Lap; 필드인 Lap 에 넣는다.
	public void insert(Tablet t) { // Tablet t = new Tablet("Samsung", "GalaxyTabS10", 1390000, true)
		// TODO Auto-generated method stub
		this.tab = t;
		// 내가 넘겨받은 태블릿 객체를 위에 private tablet tab; 필드인 tab 에 넣는다.
	}
	// 동일한 클래스에 동일한 메소드명으로 여러개 만들어 지는것 => 오버로딩
	// 단, 매개변수 종류가 달라야한다.
	// 오버로딩이 적용 되어있음
	
	public Desktop selectDeskop() {
		return desk;
	}
	public Laptop selectLaptop() {
		return lap;
	}
	
	public Tablet selectTablet() {
		return tab;
		
		String str1 = "안녕";
		String str2 = "안녕";
	}
	
	// insert 처럼 select도 같은 이름으로 하면 안되는 이유는?
	// 매개변수가 없기 때문에 불가능함 ==> 오류남
	
	// 현재는 메소드가 총 6개
	// 다형성을 적용하면 ? 2~3개로 줄이기 가능하다
	
	
	
}