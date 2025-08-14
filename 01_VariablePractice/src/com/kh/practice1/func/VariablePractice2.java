package com.kh.practice1.func;

import java.util.Scanner;

public class VariablePractice2 {

	public void inputPractice(){
	
	Scanner sc = new Scanner(System.in);         //Ctrl + SpaceBar
	System.out.print("첫번쨰정수:");
	int num1 = sc.nextInt();
	
	System.out.print("두번째정수:");
	int num2 = sc.nextInt();
	
	System.out.println("더하기 결과:" + (num1 + num2)); // 연산자가 두개가 있으면 문자를 괄호로 묶어줘야 한다.
	System.out.println("빼기 결과:" + (num1 - num2));
	System.out.println("곱하기 결과:" + (num1 * num2));
	System.out.println("나누기 몫 결과:" + (num1 / num2));

	sc.close();
	}
}
