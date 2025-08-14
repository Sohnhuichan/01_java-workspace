package com.kh.variable;

public class D_Cast {
	
	
	/*
	 * * 형변환 : 값의 자료형을 바꾸는 것
	 * 
	 * * 컴퓨터에서의 값 처리 규칙
	 * 1. 대입연산자를 기준으로 왼쪽과 오른쪽 같은 자료형이어야 한다.
	 * => 즉, 같은 자료형에 해당하는 값만 대입 가능.
	 * => 즉, 다른 자료형의 값을 대입하고자 한다면 형변환이 필수이다.
	 * 
	 *  자료형 변수명 = (자료형)값;
	 *  
	 *  2. 같은 자료형 끼리만 연산이 가능
	 *  
	 *  값 + 값 => 계산 결과도 같은 자료형으로 나옴
	 *  
	 *  * 형 변환 종류
	 *  1. 자동 형변환 => 자동으로 형변환이 이루어져서 우리가 형 변환을 시킬 필요가 없음
	 *  2. 강제 형변환 => 자동형변환이 안돼서 우리가 직접 형변환을 해줘야함
	 *  
	 * [표현법] (바꿀자료형)값
	 * * 주의사항
	 * boolean은 형변환 불가
	 * 
	 * 
	 */
	public void autoCasting() {
		/*
		 * 자동형변환
		 * 값의 범위가 작은 자료형과 큰 자료형간의 연산시
		 * 자동으로 범위가 작은 자료형을 큰 자료형을 변환 연산해줌 
		 */
		
		// 1.int(4byte) => double(8byte)
		int i1 = 12;
		double d1 =/* (double) 형변환을 자동으로 해줌 */ i1;
		System.out.println("d1 : " + d1);
		
		int i2 = 12;
		double d2 = 3.3;
		double result = /*(double)*/i2 + d2; // 12.0 + 3.3 => 15.3
		
		System.out.println("result :" + result);
		
		// 2. int(4byte) => long(8byte)
		int i3 = 1000;
		long l3 = /*(long) 자동 형변환으로 숨어있음*/i3;
		
		// 3. float(4byte) => double(8byte)
		float f4 = 1.0f;
		double d4 = /*(double)숨어있는데 자동형변환 됌*/f4;
		
		// ======= 특이케이스 =======
		// 4. long(8byte) => float(4byte)
		// float이 실수형이기 때문에 long보다 표현 가능한 수의 범위가 더 커서 자동형변환 됨!
		long l5 = 10000000000L;
		float f5 = /*(float) float가 숨어있음*/15;
		
		// 5. char(2byte) <=> int(4byte)
		int num = /*(int) int가 숨어있음*/'B';   //ASCII CODE 에 의해서 변환
		System.out.println("num : " + num);
		
		char ch = /*(char)*/119; //ASCII CODE 에의해서 변환
		System.out.println("ch : " + ch);
		
		// 각 문자들 마다 고유한 숫자가 지정되어 있기 때문에 쌍방향으로 형변환 가능	}
		// char는 음수값 저장 불가 => 값의 범위가 0~65535 *음수는 안됌*
		
		//6. byte 또는 short간의 연산
		byte b1 = 1;
		byte b2 = 10;
		
		//byte b3 = b1 + b2; // byte나 short는 연산시 무조건 int형을 처리함
								// 연산결과가 범위가 더 큰 int 형 임 => byte에 대입 불가
	}
	
	public void forceCasting() {
		// 강제형변환 : 큰 크기의 자료형을 작은 크기의 자료형으로 바꾸는 것
		
		// double(8byte) => float(4byte)
		double d1 = 4.0;
		float f1 = (float)d1; // 자동형변환이 되지 않아 명시적으로 형변환 해줘야함.
		
		// double(8byte) => int(4byte)
		int iNum = 10;
		double dNum = 5.89;
		
		//int sum = iNum + dNum; // 덧셈 연산시 자동 형변환 됨 15.89(double형)
								// 연산 결과인 double형이 int형에 대입 불가!
		
		// 에러 해결 방법
		// 방법 1. 연산결과를 int형을 강제형변환
		int iSum1 = (int)(iNum + dNum);
		System.out.println("iSum1 : " + iSum1); // 데이터 손실 발생. 형변환을 통해서 정수값만 출력됨
		
		// 방법2. double형 값 만을 int형으로 강제 형변환
		int iSum2 = iNum + (int)dNum; // 10 + 5 => 15 // 이 역시 데이터 손실 발생
		System.out.println("iSum2 : " + iSum2);
		
		//실수 값을 정수형으로 강제형변환시 소수점 아래 부분은 버려짐 ( * 데이터 손실 발생할 수 있다 *)
		double iSum3 =iNum + dNum;
		System.out.println("iSum3 : " + iSum3);
		
		// ** 데이터 손실 테스트 **
		int iNum2 = 290;
		byte bNum2 = (byte)iNum2;
		// -128 부 ~127
		System.out.println("bNum2 : " + bNum2);
	}
}
