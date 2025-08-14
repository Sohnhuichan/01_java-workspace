package com.kh.chap03_override.model.run;

import com.kh.chap03_override.model.vo.Book;

public class OverrideRun {
	public static void main(String[] args) {
		
		Book bk1 = new Book("수학의정식", "홍성대", 18000);
		
		Book bk2 = new Book("켐밸생명과학", "라이프사이언스", 45000);
				
				System.out.println(bk1/*.toString()*/);
				System.out.println(bk2);
				
				// 출력문에 레퍼런스(주소값을 담고 있는 객체)를 출력하고자 할때
				// JVM이 자동으로 해당 레퍼런스.toString() 메소드 호출
				// 오버라이딩 전 : Object 클래스의 toString() 실행 => 풀클래스명 + @ + 객체의 해쉬코드의 16진수 값 리턴
				// 오버라이딩 후 : Book 클래스의 toString( 실행 = > 해당 객체가 가지고 있는 모든 필드갑을 한 문자열로 합쳐 리턴
	}
}