package com.kh.practice.comp.func;

import java.util.Scanner;

public class UpAndDown {
	public void upDown() {

		/*
		 * 
		 * 
		 * int random = (int) (Math.random() * 100 + 1);
		 * 
		 * Scanner sc = new Scanner(System.in); int count = 0; while (true) {
		 * System.out.print("1~100 사이의 임의의 난수를 맞춰보세요. : "); int num = sc.nextInt();
		 * 
		 * 
		 * 
		 * if (num >= 1 && num <= 100) { if (num < random) { System.out.println("Up !");
		 * count++; } else if (random > num) { System.out.println("down !"); count++; }
		 * else { System.out.println("정답입니다 !!"); count++; break; } } else {
		 * System.out.println("1~100 사이의 숫자를 입력해주세요."); } } System.out.println(count +
		 * "회만에 맞추셨습니다."); }
		 */
		Scanner sc = new Scanner(System.in);

		int random = (int) (Math.random() * 100 + 1); // 1~100
		System.out.println(random);
		
		int count = 0;
		while (true) {
			System.out.print("1~100 사이의 임의의 난수를 맞춰보세요 : ");
			int num = sc.nextInt();

			if (num > 0 && num < 100) { // 잘 입력한 겨웅
					count++;
				if (num > random) {
					System.out.println("down");
				} else if (num < random) {
					System.out.println("up");
				} else { // 이때 정답 맞춤
					System.out.println("정답입니다.");
					System.out.println(count + "만에 정답 맞췄습니다.");
					break;
				}
			} else {
				System.out.println("잘못하셨습니다. 다시하십쇼.");
			}
				
		}
	}
}