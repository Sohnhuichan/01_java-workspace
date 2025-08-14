package com.kh.operator;

public class C_Arithmetic {
	
	
	/*
	 * * 산술 연산자(이항 연산자 == 두개의 값을 가지고 연산)
	 *  + - * / % 
	 *  
	 *  * / % > + - 
	 */
	
	public void method1() {
		int num1 = 10;
		int num2 = 3;
		
		
		//System.out.println("num1 + num2 = " + num1 + num2); // 앞의 +로 인해 문자열로 인식
		System.out.println("num1 + num2 = " + (num1 + num2));
		//System.out.println("num1 - num2 = " + num1 - num2); // 에러 발생 : 앞의 +로인해 문자열이 되어서 뺄수 없음
		System.out.println("num1 - num2 = " + (num1 - num2));
		System.out.println("num1 * num2 = " + num1 * num2); // 곱셈연산은 우선순위로 인해 괜찮지만 아래와 같이 가독성위해서 괄호작성
		System.out.println("num1 * num2 = " + (num1 * num2)); 
		System.out.println("num1 / num2 = " + (num1 / num2)); // 나누기 했을 떄 몫
		System.out.println("num1 % num2 = " + (num1 % num2)); // 나누기 했을 때 나머지
	
		// 값 % 2 == 0 라는건 짝수란 소리 
		// 값 % 2 == 1 라는건 홀수란 소리
		// 값 % 5 == 0 라는건 5의 배수
		// 값 % 3 == 0 라는건 3의 배수
	}
	
	public void quiz1(){
	      int a = 5; 
	      int b = 10; 
	      
	      int c = (++a) + b; // a = 6, b = 10, c = 16
	      int d = c / a; // a = 6, b = 10, c= 16, d= 2
	      int e = c % a; //    a = 6, b = 10, c = 16, d = 2, e = 4(5), f = 4
	      int f = e++;   // a = 6, b = 10, c = 16, d = 2, e = 4(5), f = 4
	      int g = (--b) + (d--);// a = 6, b = 9, c = 16, d = 2(1), e = 5, f = 4, g = 11
	      int h = 2;  
	      // a = 6(7), b = 9, c = 15, d = 1, e = 6, f = 4, g = 11(10), h = 2
	      int i = (a++) + b / (--c / f) * (g-- - d) % (++e + h); //
	      //          6 + 9 / (15 / 4) * (11 - 1)  % (6 + 2)
	   
	      System.out.println("a : " + a); // a = 7
	      System.out.println("b : " + b); // b = 9
	      System.out.println("c : " + c); // c = 15
	      System.out.println("d : " + d); // d = 1
	      System.out.println("e : " + e); // e = 6
	      System.out.println("f : " + f); // f = 4
	      System.out.println("g : " + g); // g = 10
	      System.out.println("h : " + h); // h = 2
	      System.out.println("i : " + i); // i = 12
	   }
}