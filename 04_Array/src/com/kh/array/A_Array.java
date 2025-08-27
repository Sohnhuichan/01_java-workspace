package com.kh.array;

import java.util.Scanner;

public class A_Array {

	// 변수 : 하나의 공간에 하나의 값을 담을 수 있음
	// 배열 : 하나의 공간에 여러개의 값을 담을 수 있는 개념
	// " 같은 자료형의 값" 으로만 담을 수 있음
	// 정확히ㅣ 얘기하자면 배열의 가 각 인덱스 자리에 실제 값이 담김(인덱스는 0부터 시작!!)

	public void method1() {

		// * 배열을 왜 쓰는지

		// 변수라는 것만을 이용하게 되면
		// int num1 = 0, 1, 2, 3, 4;

		int num1 = 0;
		int num2 = 1;
		int num3 = 2;
		int num4 = 3;
		int num5 = 4;
		/*
		 * 출력하고자 할 때 도 => 일일히 출력해야됨 (반복문 활용 불가) System.out.println(num1);
		 * System.out.println(num2); System.out.println(num3); System.out.println(num4);
		 * System.out.println(num5);
		 */

		/*
		 * for(int i=1; i<=5; i++) { System.out.println(num + i);
		 * 
		 * }
		 */

		// 총합계 구할 떄도 => 일일히 더해줘야함 (반복문 활용 불가)
		// int sum = num1 + num2 + num 3+ num4 + num5

		/*
		 * 1. 배열 선언 (여러개의 값을 보관할 배열을 만들겠다.) [표현법] 자료형 배열명[]; 자료형[] 배열명; => 저는 이걸로 합니다.
		 */

		// int arr[];

		// int[] arr; // 오로지 int 값만을 담을 수 있다!!

		/*
		 * 2. 배열 할당(이 배열에 몇개의 값들을 보관할껀지 크기를 지정하는 과정, 그 개수만큼 방이 만들어진다!!) 배열명 = new
		 * 자료형[배열의크기];
		 */
		// arr = new int[5];

		// ** 배열 선언과 동시에 할당 ( 배열 만듦과 동시에 크기 까지 지정)
		int[] arr = new int[5];

		/*
		 * 3. 값 대입 배열명[인덱스] = 값;
		 */
		/*
		 * 익 ㅓ반복문으로 써보는거 어떨까?
		 * 
		 * arr[0] = 0; arr[1] = 1; arr[2] = 2; arr[3] = 3; arr[4] = 4;
		 * 
		 */

		// 배열 장점: 반복문 활용 가능!!
		for (int i = 0; i <= 4; i++) { // 0 1 2 3 4
			arr[i] = i;
		}

		/*
		 * System.out.println(arr[0]); System.out.println(arr[1]);
		 * System.out.println(arr[2]); System.out.println(arr[3]);
		 * System.out.println(arr[4]);
		 */

		for (int i = 0; i <= 4; i++) {
			System.out.println(arr[i]);
		}
		System.out.println(arr); // 실제 arr이라는 박스에 "주소값" 이라는게 담겨있음.
	}

	public void method2() {
		// 배열과 선언과 동시에 할당
		int[] iArr = new int[5];
		System.out.println(iArr[0]);

		double[] dArr = new double[3];

		System.out.println(dArr[1]);

		/*
		 * * 실제 값(리터럴) 곧바로 담을 수 있는 변수를 일반 변수라고 얘기하고 주소값을 담고 있는 변수는 참조변수(레퍼런스 변수) 라고 변수
		 * 
		 * 기본자료형(boolean, char, byte, short, int, long, float, double) 으로 선언된 변수 => 실제
		 * 리터럴값을 바로 담는 변수 => 그냥 일반 변수
		 * 
		 * 참조 자료형 (int[], double[], char[], short[], 요런 배열자료형, String ..)으로 선언된 변수 =>
		 * 주소값을 담는 변수 => 참조변수 (레퍼런스 변수)
		 */

	}

	public void method3() {
		int[] iArr = new int[3]; // 0번 인덱스 ~ 2번 인덱스
		double[] dArr = new double[4]; // 0번 인덱스 ~ 3번 인덱스
		// 배열 선언하고 크기지정(할당) 까지만 한 상태
		// 그럼 각각의 인덱스에 초기화가 돼있을까?

		// 각각의 인덱스에 값 안담고 출력해보기
		// iArr 배열 출력
		for (int i = 0; i < 3; i++) {
			System.out.println(iArr[i]);
		}
		System.out.println("=====================");

		// dArr 배열 출력
		for (int i = 0; i < 4; i++) {
			System.out.println(dArr[i]);
		}

		// 내가 각 인덱스에 초기화를 하지 않아도, 값들이 담겨있음!! 왜일까?
		// Heap 이라는 공간에 절대 빈공간이 존재할 수 없음!
		// => 따라서 공간이 만들어질때 JVM이 기본적을 초기화(대입)를 진행해줌

	}

	public void method4() {
		int[] arr = new int[5];

		/*
		 * arr[0] = 1; arr[1] = 2; arr[2] = 3; arr[3] = 4; arr[4] = 5;
		 */

		for (int i = 0; i < arr.length; i++) {
			arr[i] = i + 1;
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		System.out.println(arr); // 배열의 자료형+@+주소값의 16진수 형태
		System.out.println(arr.hashCode()); // 주소값의 10진수 형태
		System.out.println("배열의길이 : " + arr.length);

		// 배열 크기 변경 요청 => 10으로
		// 안됨 못바꿈 => 단점
	}

	public void method5() {
		// 배열 쓰면서 볼 수 있는 오류(error) 들
		// int[] arr; // 크기진정 까먹음
		int[] arr = null; // 아무것도 참조하고 있지 않음..
		// 주소값을 담는 변수의 기본값은 null임.

		// System.out.println(arr); 초기화 안돼있어서 오류남
		// System.out.println(arr);
		// System.out.println(arr.hashCode());
		// System.out.println(arr.length);
		// System.out.println(arr[0]);

		// NullPointerException
		// Null 을 가지고 어떤 메소드를 호출한다거나 .을 찍어서 접근하려고 한다면
		// 항상 오류 발생 => NullPointerException
	}

	public void method6() {

		/*
		 * arr[0] = 2; arr[1] = 4; arr[2] = 6; arr[3] = 8; arr[4] = 10;
		 */
		int[] arr = new int[5];
		/*
		 * for (int i = 0; i < arr.length; i++) { arr[i] = 2 * (i+1);
		 * System.out.println(arr[i]); }
		 */
		int value = 2;
		for (int i = 0; i < arr.length; i++) {
			arr[i] = value;
			value += 2;
			System.out.println(arr[i]);
		}
		System.out.println("arr의 해쉬코드 값 : " + arr.hashCode());
		System.out.println("arr의 길이 : " + arr.length);
		/*
		 * * ArrayIndexOutOfBoundsException : 배열의 부적절한 인덱스 제시시 발생 ( 범위에서 벗어난 인덱스 제시)
		 * arr[6] = 12;
		 */
	}

	public void method7() {
		// 배열 선언, 할당, 초기화 다 동시에 하기

		// 표현법 1
		int[] arr1 = new int[] { 1, 2, 3, 4 };

		// 표현법 2
		int[] arr2 = { 1, 2, 3, 4, }; // new int[] 생략

		System.out.println(arr1 == arr2); // false
		// 각각의 변수에 담겨있는 주소값을 비교하기 때문
	}

	public void method8() {
		// 1. 크기 10짜리 정수 배열 생성
		int[] arr = new int[10];

		// 2. 반복문 활용해서 0번 인덱스 ~ 마지막 인덱스 까지 순차적을 접근 하면서 값을 대입
		// 매번 1~100 사이에 발생되는 랜덤 값

		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 100 + 1);
		}

		// 3. 반복문을 활용해서 해당 배열의 0번 인덱스 ~ 마지막 인덱스까지 담겨 있는 값 출력
		// arr[x] : xx 형식을 출력
		for (int i = 0; i < arr.length; i++) {
			System.out.println("arr[" + i + "] : " + arr[i]);
		}

	}

	public void method9() {
		// 1. 사용자에게 배열의 길이를 입력 받은후
		// 해당 그 크기만큼의 문자열 배열 생성

		Scanner sc = new Scanner(System.in);

		System.out.print("배열의 길이 : "); // 가이드 문구
		int size = sc.nextInt();

		sc.nextLine(); // 버퍼제거용

		String[] arr = new String[size];

		// 2. 반복문 활용해서 매번 사용자에게 과일명 입력 받아
		// 그 값을 매 인덱스자리에 대입 (0번 ~ 마지막 인덱스)

		for (int i = 0; i < arr.length; i++) {
			System.out.print("좋아하는 과일명 입력 : ");
			arr[i] = sc.nextLine();
		}					

		// 3. 반복문을 활용해서 0~마지막 인덱스 까지 담긴 값 출력
		for (int i = 0; i < arr.length; i++) {
			System.out.println("arr[" + i + "] : " + arr[i]);
		}
	}

	public void method10() {
		// 사용자에게 문자열 하나 입력 받은 후
		// 각각의 인덱스에 있는 문자들을 char 배열에 옮겨담기

		Scanner sc = new Scanner(System.in);

		System.out.print("문자열 입력 : ");
		String str = sc.nextLine();

		System.out.print("찾고자 하는 문자 : ");
		char ch = sc.nextLine().charAt(0);

		// 2. char 배열 생성 해두기
		char[] arr = new char[str.length()];

		// 3. 반복문 활용해서 해당 문자열에서 각 인덱스별 문자를 char 배열의 각 인덱스에 대입

		/*
		 * arr[0] = str.charAt(0); arr[1] = str.charAt(1); arr[2] = str.charAt(2); ...
		 * arr[마지막] = str.charAt(마지막);
		 */

		// 4. 반복문 활용해서 해당 배열의 0~마지막 인덱스까지 담긴 값 출력
		for (int i = 0; i < arr.length; i++) {
			arr[i] = str.charAt(i);
		}
		
		int count = 0; // 일치하는 문자가 존재할 경우 매번 1씩 증가
		for (int i = 0; i < arr.length; i++) {
			arr[i] = str.charAt(i);
			if (ch == arr[i]) {
				count++;
			}
			System.out.println("arr[" + i + "]" + arr[i]);
		}
		System.out.println("찾아진 문자 개수 : " + count);
	}

	public void method11() {
		// 사용자에게 배열의 길이 입력 그 크기만큼의 정수 배열 생성

		Scanner sc = new Scanner(System.in);

		System.out.print("정수 입력 : ");
		int size = sc.nextInt();

		int sum = 0;
		int[] arr = new int[size];
		// 반복문 활용해서 0~마지막 인덱스까지 매번 1~100 사이의 랜덤값 발생시켜 대입
		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 100 + 1);
			System.out.println("arr[" + i + "]" + arr[i]);
			// 반복문 활용해서 0~마지막 인덱스까지 출력과 동시에
			// 해당 그 인덱스에 담긴 값이 짝수인 값들의 총합도 같이 구하기!!
			
			if (arr[i] % 2 == 0) {
				sum += arr[i];
			}
		}						 
		System.out.println("해당되는 arr[i] 배열의 짝수 총합 : " + sum);
	}
}