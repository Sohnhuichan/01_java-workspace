package com.kh.operator;

import java.util.Scanner;

public class F_Triple {
	
	/*
	 *  *삼항 연산자 (항을 3개를 가지고 연산해주는 연산자)
	 * [표현법]
	 * 조건식 ? 조건식이 참일 경우 돌려줄 결과값 : 조건식이 거짓일 경우 돌려줄 결과 값
	 * 
	 * 이떄, 조건식은 반드시 true 또는 false가 나오도록 작성해야함!
	 * 주로 비교, 논리 연산자를 통해 작성할꺼임
	 * 
	 */
	
	public void method1() {
		// 입력받은 정수 값이 양수인지 아닌지 판별 후 출력
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수를 입력해주세요 : ");
		int num = sc.nextInt(); // -7
		
		// xxx은(는) xxxx.
		String result = (num > 0) ? "양수입니다." : "양수가 아닙니다.";
		System.out.println(num + "은(는) " + result);
	}
	public void method2() {
		// 입력받은 정수값이 짝수인지 홀수인지 판별후 출력
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수를 입력해주세요 : ");
		int num = sc.nextInt();
		
		String result = (num % 2 == 0) ? "짝수입니다." : "홀수입니다";
		System.out.println(num + "은(는) " + result);
		
	}
	
	public void method3() {
		 // 양수이다, 음수이다, 0 
		 Scanner sc = new Scanner(System.in);
		 System.out.println("정수 입력 :  ");
		 int num = sc.nextInt();
		 
		 String result = (num > 0) ? "양수이다." : (num == 0) ? "0이다." : "음수이다";
		 System.out.println(result);
	}
	
	public void method4() {
		// 사용자에게 종료여부를 입력 받아 판별해서 출력
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("종료 하시려면 y를 입력해주세요. : ");
		
		char ch = sc.nextLine().charAt(0);
		
		String result = (ch == 'y' || ch == 'Y') ? "프로그램을 종료합니다." : "계속 진행하겠습니다.";
		System.out.println(result);
	}
	
	public void method5( ) {
		// 입력받은 문작밧이 영어 소문자 값이 아닌지 판별 출력
		// 영문자 입력 :
		// 입력한 문자는 소문자 입니다. || 입력한 문자는 소문자가 아닙니다.
		
		
		Scanner sc = new Scanner(System.in);
	
		System.out.print("영문자 입력 : ");
		char ch = sc.nextLine().charAt(0); //next Line 에서 0번쨰를 받는다.
		
		String result = (ch >= 'A' &&  ch <= 'Z') ? "입력한 문자는 대문자 입니다." : "입력한 문자는 소문자 입니다.";
		System.out.println(ch + "는" + result);
	}
	
	public void method6() {
		// 사용자에게 두 개의 정수 값 입력 받고
		// 첫번쨰 정수 :
		// 두번쨰 정수 :
		// 연산자 입력(+ 또는 -) :
		
		// 그에 맞는 연산 결과 출력
		// 단, + 또는 - 외의 다른문자를 입력했을 경우 "잘못 입력했습니다" 출력
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("첫번째 정수 : ");
		int num1 = sc.nextInt();
		
		System.out.print("첫번째 정수 : ");
		int num2 = sc.nextInt();
		
		sc.nextLine(); // 버퍼에 남아있는 엔터제거를 위한 코드
		
		System.out.print("연산자 입력(+ 또는 - ) : ");
		char op = sc.nextLine().charAt(0);
		
		String result = (op == '+') ? (num1 + num2 + "") : op == '-' ? (num1 - num2 + "") : "잘못 입력했습니다." ;
		// num1 + num2 + "" result = 문자열이기 때문에 ""를 넣어줌으로써 문자열로 변환
		
		System.out.print("결과 : " + result);
		sc.close();
	}
}
