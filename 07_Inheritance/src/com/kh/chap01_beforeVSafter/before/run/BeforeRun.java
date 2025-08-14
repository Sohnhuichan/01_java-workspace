package com.kh.chap01_beforeVSafter.before.run;

import com.kh.chap01_beforeVSafter.before.movdel.vo.Desktop;
import com.kh.chap01_beforeVSafter.before.movdel.vo.SmartPhone;
import com.kh.chap01_beforeVSafter.before.movdel.vo.Tv;

public class BeforeRun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Desktop 객체
		// brand, pCode, pName, price, allInOne
	
		Desktop d = new Desktop("Samsung", "NT-409", "GalaxyBook", 200000000, true);

		// Desktop 객체
		// brand, pCode, pName, price, inch
		
		Tv t = new Tv("LG", "t-01", "8KOLED", 35000000, 80);
		
		// Desktop 객체
		// brand, pCode, pName, price, mobileAgency
		
		SmartPhone s = new SmartPhone("Apple", "NGT-01", "iPhone", 23000000, "AMVO LG");

		System.out.println(d.information());
		System.out.println(t.information());
		System.out.println(s.information());
		
		// 유지보수 요청 : pName => productName 으로 바꾸시오... 제조일자(createDate) 필드 추가해라...
		
		/*
		 * 세 클래스에 공통적인 필드와 메소드들이 존재함
		 * 이런 중복된 코드들을 따로 "부모클래스" 한번만 정의해두면 중복된 코드들을 줄일 수 있음
		 * => 수정과 같은 유지보수 요청이 들어왔을 떄 일일이 찾아서 수정할 필요 없이 한번만 정의해둔 부모클래스만 수정하면 전체적으로 반영됨
		 * 
		 * 세 클래스가 공통적으로 가지고 있는 것
		 * => brand, pCode, pName, price 필드들, getter / setter 메소드, information
		 *     ==> Product(상품)
		 */
	}
}
