package com.kh.chap01_poly.part02_electronic.run;


import com.kh.chap01_poly.part02_electronic.controller.ElectronicShop1;
import com.kh.chap01_poly.part02_electronic.controller.ElectronicShop2;
import com.kh.chap01_poly.part02_electronic.model.vo.Desktop;
import com.kh.chap01_poly.part02_electronic.model.vo.Electronic;
import com.kh.chap01_poly.part02_electronic.model.vo.Laptop;
import com.kh.chap01_poly.part02_electronic.model.vo.Tablet;

public class ElectronicRun {

	public static void main(String[] args) {
		// 납품업체 라고 생각하면 됨
		
		ElectronicShop1 es1 = new ElectronicShop1();
		// 객체를 생성해주기 위해서 우선 es 생성
		
		// 메소드를 써서 생성하겠음
		// 먼저 필요한 메소드를 생각해보자
		
		// 추가용 메소드 => insert
		// 데스크탑 이라는 객체를 생성해서 넘기는 메소드
		
		es1.insert(new Desktop("Apple", "iMac", 23000000, "M4"));/*데스크탑 이라는 객체를 생성*/
		// 아직은 해당 메소드가 없기 때문에 에러가 나서 추가해줘야함
		
		// 노트북 이라는 객체를 생성해서 넘기는 메소드
		es1.insert(new Laptop("Apple", "MacBook", 27900000, 2));
		// 아직은 해당 메소드가 없기 때문에 에러가 나서 추가해줘야함
		// Desktop 을 받는 메소드는 있지만, Laptop을 받는 메소드는 없어 만들어줘야한다
	
		es1.insert(new Tablet("Samsung", "GalaxyTabS10", 1390000, true));
	
		// 가게에 해당 객체들이 잘 생성됐는지 확인
		// 조회용 메소드 => select
		
		Desktop d /* 자료형 변수명 */ = es1.selectDeskop();
		
		System.out.println(d);
		
		Laptop l /* 자료형 변수명 */  = es1.selectLaptop();
		
		System.out.println(l);
		
		Tablet t /* 자료형 변수명 */ = es1.selectTablet();
		
		System.out.println(t);
		
		// toString 이라는 메소드를 이미 오버라이딩 했기 때문에
		// 주소값이 아니라 출력문이 나온다
		
		// 필드 공간을 메모리상에 만들려면 생성 해줘야함 생성을 안해주면, 메모리상에 생길수가 없음
		ElectronicShop2 es2 = new ElectronicShop2();
		
		// 추가용 메소드 => insert
		
		es2.insert(new Desktop("Apple", "IMac", 27900000, "M4"));
		es2.insert(new Laptop("Apple", "Macbook", 2790000, 4));
		es2.insert(new Tablet("Samsung", "GalaxyTabS10", 1390000, true));
	
		/*
		Desktop d = (Desktop)es2.select(0); // Desktop d 는 자식클래스 es2.select(0) 은 부모 타입이라 (큰것에서 -> 작은것) 으로 들어갈수가 없어 형변환을 해줘야함
		Laptop l = (Laptop)es2.select(1); 
		Tablet t = (Tablet)es2.select(2); 
		이런걸 다운캐스팅 이라고 한다. 강제 형변환
		*/
		
		Electronic d = es2.select(0);
		Electronic l = es2.select(1);
		Electronic t = es2.select(2);
		
		
		// toString() 할 때 부모에 있는 toString()을 불러오지 않을까?
		// 아님 = 왜 동적 바인딩 때문에
		
		System.out.println(d.toString());
		System.out.println(l.toString());
		System.out.println(t.toString());
		
		/*
		 * 다형성을 사용하는 이유
		 * 1. 부모타입 배열로 다양한 자식객체를 받을 수 있음
		 * 2. 메소드 만들때 매개변수로 다형성을 적용하게 되면 메소드의 개수가 확 줄어든다
		 * 3. 필수로 써야하는 곳이 있음 => 추상클래스(인터페이스) => 쿨래스를 추상한것(완벽한것 아님)
		 */
	}
}