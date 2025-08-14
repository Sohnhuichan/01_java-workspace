package com.kh.chap06_method.run;

import java.nio.channels.OverlappingFileLockException;
import java.util.Scanner;

import com.kh.chap06_method.controller.NonStaticMethod;
import com.kh.chap06_method.controller.OverloadingTest;
import com.kh.chap06_method.controller.StaticMethod;

public class MethodRun {

	public static void main(String[] args) {
		// ------------NonStaticMethod----------
		NonStaticMethod n = new NonStaticMethod();
		
		n.method1();   
		
		// 2. 매개변수 없고 반환값은 있는 메소드 호출
		// String str = n.method2();
		// System.out.println(str);
		System.out.println(n.method2());
		
		// 3. 매개변수 있고 반환값은 없는 메소드 호출
		// n.method3(); => 매개변수 없으면 못부름
		// n.method3(10); => 매개변수 개수 맞지 않으면 오류남
		
		// int result = n.method3(10, 20); => 반환값 없어서 오류남
		n.method3(20, 4);
		n.method3(10, 0);
		// n.method3("안녕", "잘가"); 
		
		// 4. 매개변수도 있고 반환값도 있는 메소드 호출
		// char ch = n.method4("apple", 4);
		// System.out.println(ch);
		
		// 사용자에게 매개변수를 입력 받아서 해당 메소드 호출
		
		Scanner sc = new Scanner(System.in);
		System.out.print("문자열 입력 : ");
		String str= sc.nextLine();
		
		System.out.print("인덱스 입력 : ");
		int index = sc.nextInt();
		
		// 여기서 유효성 검사 해보기
		// index가 0 이상이고 문자열 길이보다 작을때만 method4 수행
		
		if(index >=0 && index < str.length()) {
			System.out.println("결과 : " + n.method4(str, index));
		}else {
			System.out.println("인덱스 값이 부적절 하다.");
		}
		// --------------- StaticMethod -------------
		// Math.random();
		StaticMethod.method1();
		StaticMethod.method2();
		System.out.println(StaticMethod.method2());
		StaticMethod.method3("송일국");
		System.out.println(StaticMethod.method4("apple", "kiwi"));
		
		//---------------OverloadingTest--------------------
		
		OverloadingTest ot = new OverloadingTest();
		ot.test();
		ot.test(10);
		ot.test(10, "korea");
		ot.test("daft punk", 20);
		ot.test(10, 20);
		ot.test("StarCraft");
	
		// 오버로딩의 대표적인 예 => print
		System.out.println("안녕");
		System.out.println("10");
	}
}