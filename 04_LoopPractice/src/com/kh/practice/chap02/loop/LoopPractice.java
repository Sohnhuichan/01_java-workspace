package com.kh.practice.chap02.loop;

import java.util.Scanner;

public class LoopPractice {

	public void practice1() {

		Scanner sc = new Scanner(System.in);

		System.out.print("1이상의 숫자를 입력하세요. : ");
														
		int num = sc.nextInt();
		if (num > 0) {
			for (int i = 1; i <= num; i++) {
				System.out.print(i + " ");
			}
		} else {
			System.out.print("1 이상의 숫자를 입력해주세요.");
		}
	}

	public void practice2() {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println();
			System.out.print("1이상의 숫자를 입력하세요 : ");
			int num = sc.nextInt();
			if (num > 1) {
				for (int i = 1; i <= num; i++) {
					System.out.print(i + " ");
					continue;
				}
			} else {
				System.out.println("1이상의 숫자를 입력해주세요.");
			}
		}
	}

	public void practice3() {

		Scanner sc = new Scanner(System.in);

		System.out.print("1이상의 숫자를 입력하세요. : ");
		int num = sc.nextInt();

		if (num > 0) {
			for (int i = num; i >= 1; i--) {
				System.out.print(i + " ");
			}
		} else {
			System.out.print("1 이상의 숫자를 입력해주세요.");
		}
	}

	public void practice4() {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println();
			System.out.print("1이상의 숫자를 입력하세요. : ");
			int num = sc.nextInt();
			if (num > 0) {
				for (int i = num; i >= 1; i--) {
					System.out.print(i + " ");
					continue;
				}
			} else {
				System.out.print("1 이상의 숫자를 입력해주세요.");
			}
		}
	}

	public void practice5() {
		Scanner sc = new Scanner(System.in);

		int sum = 0;
		System.out.print("정수를 하나 입력하세요. : ");
		int num = sc.nextInt();

		for (int i = 1; i <= num; i++) {
			System.out.print(i);
			if (num > i) {
				System.out.print(" + ");
			}

		}

		for (int i = 1; i <= num; i++) {
			sum += i;
		}
		System.out.print(" = " + sum);
	}

	public void practice6() {

		Scanner sc = new Scanner(System.in);

		System.out.print("첫 번쨰 숫자 : ");
		int num1 = sc.nextInt();

		System.out.print("두 번쨰 숫자 : ");
		int num2 = sc.nextInt();
		if (num1 > 0 && num1 > 0) {
			if (num1 > num2) {
				for (int i = 1; num1 > num2; i++) {
					System.out.print(num2++ + " ");
				}
			} else if (num1 < num2) {
				for (int i = 1; num1 < num2; i++) {
					System.out.print(num1++ + " ");
				}
			} else {
				System.out.print("같은수는 입력 할 수 없습니다.");
			}
		} else {
			System.out.println("1이상의 숫자를 입력해주세요.");
		}
	}

	public void practice7() {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println();
			System.out.print("첫 번쨰 숫자 : ");
			int num1 = sc.nextInt();

			System.out.print("두 번쨰 숫자 : ");
			int num2 = sc.nextInt();
			if (num1 > 0 && num2 > 0) {
				if (num1 > num2) {
					for (int i = 1; num1 >= num2; i++) {
						System.out.print(num2++ + " ");
					}
				} else if (num1 < num2) {
					for (int i = 1; num1 <= num2; i++) {
						System.out.print(num1++ + " ");
					}
				} else {
					System.out.print("같은수는 입력 할 수 없습니다.");
				}
			} else {
				System.out.println("1이상의 숫자를 입력해주세요.");
			}
		}
	}

	public void practice8() {
		Scanner sc = new Scanner(System.in);

		System.out.print("숫자 : ");
		int dan = sc.nextInt();
		System.out.println("===== " + dan + " 단=====");
		for (int i = 1; i < 10; i++) {
			System.out.println(dan + " * " + i + " = " + dan * i);
		}
	}

	public void practice9() {
		Scanner sc = new Scanner(System.in);

		System.out.print("숫자 : ");
		int dan = sc.nextInt();
		if (dan < 10) {
			for (int j = 2; j <= dan; j++) {
				System.out.println("===== " + dan + " 단=====");
				for (int i = 1; i < 10; i++) {
					System.out.println(j + " * " + i + " = " + j * i);
				}
			}
		} else {
			System.out.println("9 이하의 숫자만 입력해주세요.");
		}
	}

	public void practice10() {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.print("숫자 : ");
			int dan = sc.nextInt();
			if (dan < 10) {
				for (int j = 2; j <= dan; j++) {
					System.out.println("===== " + dan + " 단=====");
					for (int i = 1; i < 10; i++) {
						System.out.println(j + " * " + i + " = " + j * i);
					}
				}
			} else {
				System.out.println("9 이하의 숫자만 입력해주세요.");
			}
		}
	}

	public void practice11() {
		/*
		 * Scanner sc = new Scanner(System.in);
		 * 
		 * System.out.print("시작 숫자 : "); int num1 = sc.nextInt();
		 * 
		 * System.out.print("공차 : "); int num2 = sc.nextInt();
		 * 
		 * int sum = 0;
		 * 
		 * System.out.print(num1 + " "); for (int i = 0; i < 9; i++) {
		 * 
		 * System.out.print((num1 += num2) + " "); }
		 */

		Scanner sc = new Scanner(System.in);

		System.out.print("시작 숫자 : ");
		int start = sc.nextInt();

		System.out.print("공차 : ");
		int gap = sc.nextInt();

		int result = start; // 4
		for (int i = 1; i <= 10; i++) {
			System.out.print(start);
			result += gap;
		}

	}

	public void practice12() {
		/*
		 * Scanner sc = new Scanner(System.in);
		 * 
		 * 
		 * while(true){ System.out.print("연산자(+, -, *, /, %) : "); String cal =
		 * sc.nextLine();
		 * 
		 * if (cal.equals("exit")) { System.out.println("프로그램을 종료합니다."); break; }
		 * 
		 * int result = 0;
		 * 
		 * System.out.println(); System.out.print("정수 1 : "); int num1 = sc.nextInt();
		 * System.out.print("정수 2 : "); int num2 = sc.nextInt(); sc.nextLine();
		 * 
		 * if(( num2 == 0) && cal.equals("/")) {
		 * System.out.println("0으로 나눌 수 없습니다. 다시 입력해주세요.");
		 * 
		 * }else{ switch (cal) { case "+": result = num1 + num2; break; case "-": result
		 * = num1 - num2; break; case "*": result = num1 * num2; break; case "/": result
		 * = num1 / num2; break; case "%": result = num1 % num2; break; default:
		 * System.out.println("없는 연산자입니다. 다시 입력해주세요."); break; } } if(cal.equals("+") ||
		 * cal.equals("-") || cal.equals("*") || cal.equals("/") || cal.equals("%")) {
		 * System.out.printf("%d %s %d = %d\n", num1, cal, num2, result); } }
		 * 
		 */

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.print("연산자(+,-,*,/,%) : ");
			String op = sc.nextLine();

			if (op.equals("exit")) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}

			System.out.print("정수1 입력 : ");
			int num1 = sc.nextInt();

			System.out.print("정수2 입력 : ");
			int num2 = sc.nextInt();

			sc.nextLine();
			int result = 0;
			if (op.equals("/") && num2 == 0) {
				System.out.println("0으로 나눌 수 없습니다. 다시 입력해라.");
			} else {
				switch (op) {
				case "+":
					result = num1 + num2;
					break;
				case "-":
					result = num1 - num2;
					break;
				case "*":
					result = num1 * num2;
					break;
				case "/":
					result = num1 / num2;
					break;
				case "%":
					result = num1 % num2;
					break;
				default:
					System.out.println("없는 연산자 입니다. 다시 입력해주세요.");
					continue;
				}
			}
			System.out.printf("%d %s %d =%d", num1, op, num2, result);
		}
	}
	
	public void practice13() {

		Scanner sc = new Scanner(System.in);

		System.out.print("정수 입력 : ");
		int num = sc.nextInt();
		for (int j = 1; j <= num; j++) {
			System.out.println();
			for (int i = 1; i <= j; i++) {
				System.out.print("*");
			}
		}
	}

	public void practice14() {

		Scanner sc = new Scanner(System.in);

		System.out.print("정수 입력 : ");
		int num = sc.nextInt(); // 4

		for (int j = 1; j <= num; j++) {// 1
			for (int i = num; i >= j; i--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
