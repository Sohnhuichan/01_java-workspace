package com.kh.practice.array;

import java.io.BufferedReader;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice {
	public void practice1() {

		int[] arr = new int[10];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = i + 1;
			System.out.print(arr[i] + " ");
		}
	}

	public void practice2() {
		int[] arr = new int[10];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr.length - i;
			System.out.print(arr[i] + " ");
		}
	}

	public void practice3() {

		Scanner sc = new Scanner(System.in);

		System.out.print("양의 정수 : ");
		int size = sc.nextInt();
		int[] arr = new int[size];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = i + 1;
			System.out.print(arr[i] + " ");
		}
	}

	public void practice4() {
		String[] str = new String[5];
		str[0] = "사과";
		str[1] = "귤";
		str[2] = "포도";
		str[3] = "복숭아";
		str[4] = "참외";

		System.out.print(str[1]);
	}

	public void practice5() {

		Scanner sc = new Scanner(System.in);

		System.out.print("문자열 : ");
		String str = sc.nextLine();

		System.out.print("문자 : ");
		char ch = sc.nextLine().charAt(0);

		char[] arr = new char[str.length()];
		
		int count = 0;
		System.out.print(str + "에 " + ch + "가 존재하는 위치(인덱스) : ");
		for (int i = 0; i < str.length(); i++) {
			arr[i] = str.charAt(i);
			if (arr[i] == ch) {
				System.out.print((1 + i) + " ");
				count++;
			}
		}
		System.out.println();
		System.out.println(ch + " 개수 " + ": " + count);
	}

	public void practice6() {

		String day[] = { "월요일", "화요일", "수요일", "목요일", "금요일", "토요일", "일요일" };

		Scanner sc = new Scanner(System.in);

		System.out.print("0 ~ 6 사이 숫자 입력 : ");
		int num = sc.nextInt();

		if (num >= 0 && num < 7) {
			System.out.println(day[num]);
		} else {
			System.out.println("잘못 입력하셨습니다.");
		}
	}

	public void practice7() {

		Scanner sc = new Scanner(System.in);

		System.out.print("정수 : ");
		int size = sc.nextInt();

		int[] arr = new int[size];
		int sum = 0;

		for (int i = 0; i < arr.length; i++) {
			System.out.print("배열 " + i + "번쨰 " + "인덱스에 넣을 값 : ");
			int input = sc.nextInt();
			arr[i] = input;
			sum += arr[i];
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.println("총합 : " + sum);
	}

	public void practice8() {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.print("정수 : ");
			int num = sc.nextInt();

			if (num % 2 == 1 && num >= 3) {

				int[] arr = new int[num];

				int sum = 0;
				for (int i = 0; i < arr.length; i++) {
					arr[i] = i + 1;
					if ((arr.length / 2) < i) {
						sum += 2;
						arr[i] -= sum;
					}
					System.out.print(arr[i]);
				}
				break;
			} else {
				System.out.println("다시 입력하세요.");
			}
		}
	}

	public void practice9() {

		Scanner sc = new Scanner(System.in);

		System.out.print("치킨 이름을 입력하세요 : ");
		String chickenName = sc.nextLine();

		String[] chicken = { "호식이", "불닭", "치즈불닭", "피자", "모짜렐라" };

		int count = 0;

		for (int i = 0; i < chicken.length; i++) {
			if (chickenName.equals(chicken[i])) {
				count++;
			}
		}

		if (count > 0) {
			System.out.println(chickenName + "치킨 배달 가능");
		} else {
			System.out.println(chickenName + "치킨은 없는 메뉴 입니다.");
		}
	}

	public void practice10() {

		Scanner sc = new Scanner(System.in);
		System.out.print("주민등록번호(-포함) : ");
		String orginId = sc.nextLine();
		
		char[] orginIdArr = new char[orginId.length()];
		char[] copyIdArr = new char[orginId.length()];
														
		for (int i = 0; i < orginId.length(); i++) {			
			orginIdArr[i] = orginId.charAt(i);						
			// System.out.print(orginIdArr[i]);				

			copyIdArr[i] = orginIdArr[i];

			// System.out.print(copyIdArr[i]);
		}

		System.out.println();
		for (int i = 8; i < orginId.length(); i++) {
			copyIdArr[i] = '*';
		}
		for (int i = 0; i < orginId.length(); i++) {
			System.out.print(copyIdArr[i]);
		}
	}

	public void practice11() {

		int[] randomArr = new int[10];

		for (int i = 0; i < 10; i++) {
			int random = (int) (Math.random() * 10 + 1);
			randomArr[i] = random;
			System.out.print(randomArr[i] + " ");
		}
	}

	public void practice12() 
	{
		int[] arr = new int[10];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 10 + 1);
		}
		// 정렬 = > 버블 정렬
		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 1; j < arr.length; j++) {
				if (arr[j - 1] > arr[j]) {
					temp = arr[j - 1];
					arr[j - 1] = arr[j];
					arr[j] = temp;

				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i] + " ");
		}
	}

	public void practice13() {
		int[] arr = new int[10];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 10 + 1);
			for (int j = 0; j < i; j++) { // 앞에 것이랑 비교
				if (arr[i] == arr[j]) {
					i--;
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	public void practice14() {
		int[] lotto = new int[6];
		for (int i = 0; i < lotto.length; i++) {
			lotto[i] = (int) (Math.random() * 45 + 1);
			for (int j = 0; j < i; j++) { // 앞에 것이랑 비교
				if (lotto[i] == lotto[j]) {
					i--;
				}
			}
		}

		// 오름차순 정렬

		int temp = 0;
		for (int i = 0; i < lotto.length; i++) {
			System.out.println();
			for (int j = 1; j < lotto.length; j++) {
				if (lotto[j - 1] > lotto[j]) {
					temp = lotto[j - 1];
					lotto[j - 1] = lotto[j];
					lotto[j] = temp;
				}
			}
		}

		for (int i = 0; i < lotto.length; i++) {
			System.out.print(lotto[i] + " ");
		}
	}

	public void practice15() {

		Scanner sc = new Scanner(System.in);

		System.out.print("문자열 : ");
		String str = sc.nextLine();

		char[] arr = new char[str.length()];
		int count = 0;

		System.out.print("문자열에 있는 문자 : ");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = str.charAt(i);

			boolean flag = true; // 겹치지 않음

			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					flag = false; // 겹쳤다.
				}
			}
			if (flag == true /* == flag */) { // 안겹칠떄만 출력!!
				count++;
				if (i == 0) { // 첫글자 일 떄
					System.out.print(arr[i]);
				} else {
					System.out.print(", " + arr[i]);
				}
			}
		}
		System.out.println("\n 문자개수 : " + count);
	}

	public void practice16() {
		Scanner sc = new Scanner(System.in);

		System.out.println("배열의 크기를 입력해주세요 : ");
		int size = sc.nextInt();

		sc.nextLine(); // 버퍼 제거

		String[] arr1 = new String[size];

		for (int i = 0; i < arr1.length; i++) {
			System.out.println(i + 1 + "번쨰 문자열 : ");
			arr1[i] = sc.nextLine();
		}

		while (true) {
			System.out.println("더 입력하시겠습니까? : ");
			char yn = sc.nextLine().charAt(0);
			if (yn == 'Y' || yn == 'y') {
				System.out.print("더 입력하고 싶은 개수 : ");
				int num = sc.nextInt();

				sc.nextLine();

				// 깊은 복사
				String[] arr2 = Arrays.copyOf(arr1, arr1.length + num); // copy method 사용하기

				for (int i = arr1.length; i < arr2.length; i++) {
					System.out.println(i + 1 + "번쨰 문자열 : ");
					arr2[i] = sc.nextLine();
				}
				// 얕은 복사
				arr1 = arr2; // 주소 재 선언
			} else if (yn == 'N' || yn == 'n') {
				System.out.print("[");
				for (int i = 0; i < arr1.length; i++) {

					if (i == arr1.length - 1) {
						System.out.println(arr1[i] + "]");
					} else {
						System.out.print(arr1[i] + " ,");
					}
				}
				break; // while 문 빠져나가는 break;
			}
		}
	}
}
