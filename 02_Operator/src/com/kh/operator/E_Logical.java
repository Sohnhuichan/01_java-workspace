package com.kh.operator;

import java.util.Scanner;

public class E_Logical {
	
	/*
	 * * 논리 연산자 (이항 연산자)
	 * 	 두개의 논리값을 연산해주는 연산자
	 * 
	 *   논리값 && 논리값 : 왼쪽과 오른쪽 둘다 true일 경우 결과값은 true
	 *   논리값 || 논리값 : 왼쪽과 오른쪽 둘중에 하나라도 true일 경우 결과값은 true 
	 */
	
	public void method1() {
		// 사용자가 입력한 정수값이 1부터 100 사이의 값인지 확인
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 하나 입력 : ");
		int num = sc.nextInt();
		
		// boolean result = (1 <= num <= 100);
		boolean result = (num >= 1) && (num <=100); // num의 값이 1이상 "이고" "그리고" num 값이 100 이하인 경우
		// && 의미 : ~이고, 그리고, ~하면서
		
		System.out.println("사용자가 입력한 값이 1이상 100이하 입니까? : " + result);
		
		// && : 두개의 조건 모두가 true 여야 && 연산의 결과값이 최종적으로 true
		//      둘중에 하나라도 false 가 있을경우 && 연산의 결과값은 false
	}
	
	public void method2() {
		// 사용자가 입력한 문자하나값이 영어 대문자인지 확인
		// 'A' ~ 'Z' : 65 ~ 90
		
		// 사용자가 입력한 값이 대문자 입니까?
		
		System.out.print("문자 하나를 입력 : ");
		
		
		Scanner sc = new Scanner(System.in);
		
		
		char ch = sc.nextLine().charAt(0);
		//첫번쨰 방법
		//boolean result = (ch >= 65) && (ch <= 90);
		
		//두번쨰 방법
		boolean result = (ch >= 'A') && (ch <= 'Z');
		
		System.out.println("대문자가 맞습니까? " + result);
		
		sc.close();
	}
	
	public void method3() {
		// 사용자에게 성별을 입력 받은 후 여자인지 확인
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("성별을 입력해주세요 (M/F) : ");
		char gender = sc.nextLine().charAt(0);
		
		boolean result = (gender == 'F') || (gender == 'f');
		// || 의미 : ~이거나, 또는 ~ 
	
		System.out.println("사용자가 여자 입니까 ? : " + result);
		
		// || : 두 개의 조건 중 하나라도 true가 있다면 || 연산의 결과값은 true
		//      두 개의 조건 모두 false일 경우 || 연산의 결과값은 false
	}
	
	public void method4() {
		// 사용자에게 입력을 받아 게임을 종료하는 프로그램
		Scanner sc = new Scanner(System.in);
		
		System.out.println("게임을 종료하시려면 y를 입력하시오 : ");
		char ch = sc.nextLine().charAt(0);
		
		boolean result = (ch == 'y') || (ch == 'Y');
		
		System.out.println("사용자가 입력한 값이 y 또는 Y입니까? " + result);
	}
	
	/*
	 * && : 두개의 조건이 모두 true 여야 결과값이 true (AND == 이고, 그리고, ~이면서, 뿐만아니라)
	 * 
	 * true && true 	=> true
	 * true && false 	=> false
	 * false && true 	=> false
	 * false && false 	=> false
	 *
	 * ** && 연산자를 기준으로 앞의 결과가 false일 경우 뒤의 조건은 굳이 실행하지 않습니다. **
	 * 
	 * || : 두 개의 조건 중 하나라도 true라면 결과 값이 true임 (OR == 또는, ~ 이거나)
	 *  
	 * true || true		=> true
	 * true || false	=> true
	 * false || true	=> true
	 * false || false 	=> false
	 * 
	 * ** || 연산자 기준으로 앞의 결과가 true일 경우 뒤의 조건은 굳이 실행하지 않는다. ** 
	 */
	
	 public void method5() {
		 int num1 = 10;
		 boolean result1 = (num1 < 5) && (++num1 > 0);
		 System.out.println("result1 : " + result1);
		 System.out.println("&& 연산 후의 num의 값 : " + num1);
		 
		 boolean result2 = (num1 > 5) && (++num1 > 0);
		 System.out.println("result2 : " + result2);
		 System.out.println("&& 연산 후의 num의 값 : " + num1);
		 	
		 int num2 = 10;
		 boolean result3 = (num2 > 20) || (++num2 > 0);
		 System.out.println("result3 : " + result2);
		 System.out.println("|| 연산 후의 num2의 값 : " + num2);
		 
		 boolean result4 = (num2 < 20) || (++num2 > 0);
		 
		 //Dead code (절때 실행 될 일 없는 코드)
		 
		 System.out.println("result4 : " + result2);
		 System.out.println("|| 연산 후의 num2의 값 : " + num2);
	 }
}