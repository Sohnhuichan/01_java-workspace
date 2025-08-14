package com.kh.chap03_class.run;

import com.kh.chap03_class.model.vo.Person;
import com.kh.chap03_class.model.vo.Product;

public class ClassRun {
	
	public static void main(String[] args) {
		
		Person p = new Person();
		
		System.out.println(p.getId());
		System.out.println(p.getAge());
		
		// 생성 후에 필드에 담긴 값을 곧바로 알아보면
		// 초기화 값이 들어있음!1 => JVM이 넣어놨다!
		

		p.setId("user01");
		p.setPwd("pwd01");
		p.setName("로하");
		p.setAge(20);
		p.setGender('M');
		p.setPhone("01067975835");
		p.setEmail("archive19971020@gmail.com");
		
		System.out.println("=== 값 대입 후 ===");
		
		System.out.println(p.getId());
		System.out.println(p.getPwd());
		System.out.println(p.getName());
		System.out.println(p.getAge());
		System.out.println(p.getGender());
		System.out.println(p.getPhone());
		System.out.println(p.getEmail());
		
		System.out.println();
		System.out.println("======================");
		System.out.println();
		
		//Product p1 = new Product();
		
		// 1. 첫뻔재 방법 : 기본 생성자로 객체 생성 후 setter 메소드 호출해서 값 대입
		/*
		p1.setpName("Galaxy");
		p1.setPrice(1200000);
		p1.setBrand("Samsung");
		
		System.out.println("pName : " + p1.getpName() + ", price : " + p1.getPrice() + ", Bramd : " + p1.getBrand());
		*/
		
		// 2. 두번쨰 방법 : 매개변수 생성자로 생성과 동시에 값 초기화
		
		Product p2 = new Product("아이폰", 1300000, "에플"); // 순서 꼭 지키자
			
		System.out.println("pName : " + p2.getpName() + " , price : " + p2.getPrice() + ", brand : " + p2.getBrand());
	
		Product p1 = new Product("Galaxy", 1200000, "Samsung");
		System.out.println("pName : " + p1.getpName() + " , price : " + p1.getPrice() + ", brand : " + p1.getBrand());
	
			System.out.println("=== 메소드 만들고 난후 ===");
			System.out.println(p1.information());
			System.out.println(p2.information());
			
			p1.setpName(null);
			

			Product ph1 = new Product();
			ph1.setpName("배틀쿠르져");
			ph1.setPrice(400);
			ph1.setBrand("테란");
			
			Product ph2 = new Product();
			ph2.setpName("캐리어");
			ph2.setPrice(350);
			ph2.setBrand("프로토스");
			
			Product ph3 = new Product();
			ph3.setpName("울트라리스크");
			ph3.setPrice(200);
			ph3.setBrand("저그");
			
			System.out.println("shc");
			System.out.println("=== 상품1 ===");
			System.out.println("상품명 : " + ph1.getpName());
			System.out.println("가격 : " + ph1.getPrice());
			System.out.println("브랜드 : " + ph1.getBrand());
			
			System.out.println("=== 상품2 ===");
			System.out.println("상품명 : " + ph2.getpName());
			System.out.println("가격 : " + ph2.getPrice());
			System.out.println("브랜드 : " + ph2.getBrand());
			
			System.out.println("=== 상품3 ===");
			System.out.println("상품명 : " + ph3.getpName());
			System.out.println("가격 : " + ph3.getPrice());
			System.out.println("브랜드 : " + ph3.getBrand());
			
			Person ps = new Person("Jumong", "Jumong97", "주몽", 27, '남', "01067975835", "elwlahs963@naver.com");
			
			ps.information();
			
			
	}
}
