package com.kh.chap01_poly.part02_electronic.controller;

import com.kh.chap01_poly.part02_electronic.model.vo.Desktop;
import com.kh.chap01_poly.part02_electronic.model.vo.Electronic;
import com.kh.chap01_poly.part02_electronic.model.vo.Laptop;
import com.kh.chap01_poly.part02_electronic.model.vo.Tablet;

// 다형성 개념을 적용했을 때
public class ElectronicShop2 {
	
	// 용산 전자상가
	// 자리를 마련하자
	
	// 다형성 : 부모타입 레퍼런스 하나로 다양한 자식 객체를 담을 수 있음
	
	// 부모 : Electrnoic
	// 자식 : Desktop, Laptop, Tablet
	
	// Parent[] arr = new Parent[4];
	// arr[0] = new Child1(1, 2, 4);
	// arr[1] = new Child2(4, 5, 6);
	
	// 부모타입 배열로 모든 자식 객체 다루기
	private Electronic[] elec = new Electronic[3];
	private int count = 0; // 전역변수는 캡슐화를 무조건 해야한다
	private int index = 0; // 전역변수는 캡슐화를 무조건 해야한다
	
	
	
	// insert 함수 구현
	// 매개변수 => Desktop, Laptop, Tablet 전부 다 받을 수 있어야 함
	// 이걸 다 받을 수 있는 부모 Electronic 으로 생성
	
	public void insert(Electronic anything) {
		//elect[?] = anything;
		elec[count++] = anything; 
		
		// 맨처음 => count : 0 이었을 경우
		// es2.insert(new Desktop("Apple", "IMac", 27900000, "M4"));
		
		// Electronic anything = new new Desktop("Apple", "IMac", 27900000, "M4"));
		// elec[0] anything
		
		// 그 다음 => count : 1 이었을경우
		// es.insert(new Laptop("Apple", "Macbook", 2790000, 4));
		// Electronic anything; =  new new Laptop("Apple", "Macbook", 2790000, 4); 부모클래스로 자식객체 생성 -> 다형성
		// elec[1] = anything;
		
		// 그 다음 => count : 2 이었을경우
		// es.insert(es2.insert(new Tablet("Samsung", "GalaxyTabS10", 1390000, true));
		// Electrnoic anything =new Tablet ("Samsung", "GalaxyTabS10", 1390000, true);
		// elect[2] = anything;
		}
		
		// 조회용 메소드
		public Electronic select(int index/*자료형 변수명*/) {
			// elec 배열에 있는 값들을 출력해야됨
			// 사용자가 원하는 인덱스를 받아와야함
			return elec[index]; // void는 안됨, 3개를 다 받아줄 수 있는 부모타입 Electronic 으로 반환형 해줘야함
		}
	}