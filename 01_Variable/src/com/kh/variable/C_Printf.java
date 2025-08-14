package com.kh.variable;

public class C_Printf {

	public void printfTest() {
		
		// System.out.print(출력 하고자 하는 값); // 출력만 함 (줄바꿈 발생 x)
		// System.out.println(출력 하고자 하는 값); 한칸 엔터 
		
		//System.out.print("안녕히가세요");
		//System.out.print("잘가요");
		
		// System.out.println("안녕하세요");
		// System.out.println("잘가요");
		
		//출력문 메소드 :  sysout + Ctrl + SpaceBar -> System.out.println();
		
		// System.out.printf("출력 하고자 하는 형식(포맷)",출력하고자 하는 값)
		// 출력하고자 하는 값들이 제시한 형식에 맞춰서 출력만 진행 (줄바꿈 발생 x)
		
		/*
		 *  포맷 안에서 쓰일 수 있는 키워드
		 *  %d : 정수 -> decimal
		 *  %c : 문자 -> character
		 *  %s : 문자열 -> String
		 *  %f : 실수 -> float
		 */
		
		int iNum1 = 10;
		int iNum2 = 20;
		
		// "10 20"
		
		System.out.println(iNum1 + " " + iNum2);
		System.out.printf("%d %d", iNum1, iNum2);
		System.out.println(); // 줄 바꿈 하고 싶다면 이걸 쓰자
		// System.out.printf("%d %d%%",iNum1, iNum2); // % 출력
		
		// System.out.printf("%d %d", iNum1); 인자를 부족하게 주면 안됌
		System.out.printf("%d %d", iNum1 , iNum1, iNum2); // 값을 넘치게 주는건 오류는 안나지만 그 이후의 값은 무시 
		System.out.println();
		System.out.printf("%5d\n", iNum1);// 양수 5 오른쪽 정렬
		System.out.printf("%-5d\n", iNum1);// 음수 5 왼쪽 정렬
		
		// 데이터를 정렬하고자 할떄 사용한다.
		
		System.out.printf("%5d\n", 250);
		System.out.printf("%5d\n", 3000);
		System.out.printf("%5d\n", 16);
		
		double dNum1 = 1.23456789;
		double dNum2 = 4.53;
		
		System.out.printf("%f\t %f\n", dNum1, dNum2); // 무조건 소수점 아래 6째 자리까지 보여줌
		System.out.printf("%.2f %.3f\n", dNum1, dNum2); // %.2f %.3f 소수점 2번째 3번째 자리까지만 보여줌
		
		char ch = 'a';
		String str = "Hello";
		
		System.out.printf("%c %s %s\n", ch , str , ch); //
		System.out.printf("%C %S %S\n", ch , str , ch); // %C %S %S 대문자로 출력
	}
}