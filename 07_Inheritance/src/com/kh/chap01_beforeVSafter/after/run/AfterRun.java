package com.kh.chap01_beforeVSafter.after.run;

import com.kh.chap01_beforeVSafter.after.model.vo.Desktop;
import com.kh.chap01_beforeVSafter.after.model.vo.SmartPhone;
import com.kh.chap01_beforeVSafter.after.model.vo.Tv;

public class AfterRun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
									
		/*
		 * * 상속의 장점
		 * - 보다 적은양의 코드로 새로운 클래스 작성 가능
		 * - 중복된 코드를 별도로 관리하기 때문에 코드의 추가나 변경에 용이 ( 프로그램의 생산성과 유지 보수 좋음)
		 */
		
		// Desktop 객체 생성
		// brand, pCode, pName, price, allInOne
		
		Desktop d = new Desktop("Samsung", "NT-409", "GalaxyBook", 20000000, true);
	
		
		// Tv 객체 생성 
		// brand, pCode, pName, price, inch
		Tv t = new Tv("LG", "T-01", "16K OLED", 350000000, 90);
		
		// SmartPhone 객체 생성
		// brand, pCode, pName, price, mobileAgency
		
		SmartPhone sp = new SmartPhone("Apple", "16", "iPhone", 23000000, "AMVO LG");

		System.out.println(d.information());
		System.out.println(t.information());
		System.out.println(sp.information());
		
		sp.setPrice(2000000); // 부모 클래스에 있는 메소드 호출
		sp.setMobileAgency("LG"); // 자식 클래스에 있는 메소드 호출
		System.out.println(sp.information()); // 오버라이딩
		
		/*
		 * * 상속의 특징
		 * - 자식객체를 가지고 부모클래스에 있는 메소드를 마치 내것처럼 호출 가능
		 * - 부모클래스에 있는 메소드를 오버라이딩을 통해 자식 클래스에서 재정의 가능
		 * => 오버라이딩을 하는 순간 자식클래스에 있는 메소드가 우선권을 가짐
		 * 
		 * 클래스간의 상속은 다중상속이 불가능하다. (단일 상속만 가능)
		 */
	}	
}																
