package com.kh.practice.comp.func;

import java.util.Scanner;

public class CompExample {

	public void practice1() {
		Scanner sc = new Scanner(System.in);

		System.out.print("정수 : ");
		int num = sc.nextInt();

		for (int i = 1; i <= num; i++) {
			if (i % 2 == 1) {
				System.out.print("박");
			} else {
				System.out.print("수");
			}
		}
	}

	public void practice2() {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.print("정수 : ");
			int num = sc.nextInt();
			if (num > 0) {
				for (int i = 1; i <= num; i++) {
					if (i % 2 == 1) {
						System.out.print("박");
					} else {
						System.out.print("수");
						if (num > 0) {
						}
					}
				}
			} else {
				System.out.println("양수가 아닙니다.");
			}
			System.out.println();
		}
	}

	public void practice3() {
		Scanner sc = new Scanner(System.in);

		System.out.print("문자열 : ");
		String str = sc.nextLine();

		System.out.print("문자 : ");
		char ch = sc.nextLine().charAt(0);

		int count = 0;
		for (int i = 0; i < str.length(); i++) { // String 만 참조 자료형
			if (str.charAt(i) == ch) {
				count++;
			}
		}
		System.out.println(str + "안에 포함된 " + ch + " 개수 : " + count);
	}

	public void practice4() {

		/*
		 * 
		 * Scanner sc = new Scanner(System.in);
		 * 
		 * while (true) { System.out.print("문자열 : "); String str = sc.nextLine();
		 * 
		 * System.out.print("문자 : "); char ch = sc.nextLine().charAt(0);
		 * 
		 * int count = 0; for (int i = 0; i < str.length(); i++) { // String 만 참조 자료형 if
		 * (str.charAt(i) == ch) { count++; } } System.out.println(str + "안에 포함된 " + ch
		 * + " 개수 : " + count);
		 * 
		 * System.out.println();
		 * 
		 * System.out.print("더 하시겠습니까?(Y/N) : "); char as = sc.nextLine().charAt(0); if
		 * (as == 'Y' || as == 'y') { } else if (as == 'N' || as == 'n') {
		 * System.out.println("종료하겠습니다."); break; } else {
		 * System.out.println("잘못된 대답입니다. 다시 입력해주세요."); } } }
		 */

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.print("문자열 : ");
			String str = sc.nextLine();

			System.out.print("문자 : ");
			char ch = sc.next().charAt(0);

			int count = 0;
			for (int i = 0; i < str.length(); i++) {
				if(str.charAt(i) == ch) {
					count++ ;
				}
			}
			System.out.println("포함된 개수 : " + count);
			System.out.println("더할래> : ");
			char yn = sc.nextLine().charAt(0);
			
			if(yn == 'n' || yn == 'N') {
				System.out.println("종료합니다.");
				break;
			}else if(yn == 'Y' || yn =='Y') {
			
			}else {
				System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
			}
		}
	}
}
