package com.kh.practice.comp.func;

import java.util.Scanner;

public class RockPaperScissors {

	public void rps() {
		/*
		 * Scanner sc = new Scanner(System.in);
		 * 
		 * int wCount = 0; int dCount = 0; int lCount = 0;
		 * System.out.print("당신의 이름을 입력해주세요. : "); String name = sc.nextLine(); while
		 * (true) { System.out.println(); System.out.print("가위바위보 : "); String ursp =
		 * sc.nextLine(); if (ursp.equals("exit")) { break; } else if (ursp.equals("바위")
		 * || ursp.equals("가위") || ursp.equals("보")) { // 1 = 가위, 2 = 바위, 3 = 보 int crps
		 * = (int) (Math.random() * 3 + 1);
		 * 
		 * 
		 * if (crps == 1 && ursp.equals("바위")) { System.out.println("컴퓨터 : 가위");
		 * System.out.println(name + " : " + ursp ); System.out.println("이겼습니다.");
		 * wCount++; } else if (crps == 1 && ursp.equals("보")) {
		 * System.out.println("컴퓨터 : 가위"); System.out.println(name + " : " + ursp );
		 * System.out.println("졌습니다."); lCount++; } else if (crps == 1 &&
		 * ursp.equals("가위")) { System.out.println("컴퓨터 : 가위"); System.out.println(name
		 * + " : " + ursp ); System.out.println("비겼습니다."); dCount++; } else if (crps ==
		 * 2 && ursp.equals("보")) { System.out.println("컴퓨터 : 바위");
		 * System.out.println(name + " : " + ursp ); System.out.println("이겼습니다.");
		 * wCount++; } else if (crps == 2 && ursp.equals("가위")) {
		 * System.out.println("컴퓨터 : 바위"); System.out.println(name + " : " + ursp );
		 * System.out.println("졌습니다. ㅠㅠ"); lCount++; } else if (crps == 2 &&
		 * ursp.equals("바위")) { System.out.println("컴퓨터 : 바위"); System.out.println(name
		 * + " : " + ursp ); System.out.println("비겼습니다."); dCount++; } else if (crps ==
		 * 3 && ursp.equals("가위")) { System.out.println("컴퓨터 : 보");
		 * System.out.println(name + " : " + ursp ); System.out.println("이겼습니다.");
		 * wCount++; } else if (crps == 3 && ursp.equals("보")) {
		 * System.out.println("컴퓨터 : 보"); System.out.println(name + " : " + ursp );
		 * System.out.println("비겼습니다."); dCount++; } else if (crps == 3 &&
		 * ursp.equals("보")) { System.out.println("컴퓨터 : 가위"); System.out.println(name +
		 * " : " + ursp ); System.out.println("졌습니다. ㅠㅠ"); lCount++; } }else {
		 * System.out.println("잘못 입력하셨습니다."); }
		 * 
		 * } System.out.println(name + "님의 전적 " + (wCount + lCount + dCount) + " 전 " +
		 * wCount + "승 " + dCount + "무 " + lCount + "패" );
		 */

		Scanner sc = new Scanner(System.in);

		int total = 0; // 전
		int win = 0; // 승
		int tie = 0; // 무
		int lose = 0; // 패

		System.out.print("당신의 이름을 입력해주세요 : ");
		String name = sc.nextLine();

		while (true) {
			int random = (int) (Math.random() * 3 + 1); // 1, 2, 3

			String com = "";

			switch (random) {
			case 1:
				com = "가위";
				break;
			case 2:
				com = "바위";
				break;
			case 3:
				com = "보";
				break;
			}
			System.out.print("가위바위보 : ");
			String user = sc.nextLine();

			if (user.equals("exit")) {
				// 전승무패 출력
				System.out.printf("%d전 %d승 %d무 %d패", total, win, tie, lose);
				break;
				// 끝내
			} else if (user.equals("가위") || user.equals("바위") || user.equals("보")) {

				System.out.println("컴퓨터 : " + com);
				System.out.println(name + " : " + user);

				String result = "";

				if (com.equals(user)) {
					result = "비겼습니다!";
				}
				if (com.equals("가위")) { // com이 가위를 낸 경우
					switch (user) {
					case "바위":
						result = "이겼습니다.";
						break;
					case "보":
						result = "졌습니다.";
						break;
					}
				} else if (com.equals("바위")) { // com이 바위를 낸 경우
					switch (user) {
					case "가위":
						result = "졌습니다";
						break;
					case "보":
						result = "이겼습니다.";
						break;
					}
				} else { // com이 보를 넨 경우
					switch (user) {
					case "가위":
						result = "이겼습니다.";
						break;
					case "바위":
						result = "졌습니다.";
						break;
					}
				}
				System.out.println(result);
				System.out.println();
				total++; // 전
				switch (result) {
				case "이겼습니다.":
					win++;
					break;
				case "졌습니다.":
					lose++;
					break;
				default:
					tie++;
					break;
				}
			} else {
				System.out.println("잘못 입력하셨습니다.");
			}
		}
	}
}