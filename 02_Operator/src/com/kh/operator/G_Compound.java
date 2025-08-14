package com.kh.operator;

public class G_Compound {
	/*
	 * 복합 대입연산자
	 * 산술연산자 대입연산자가 결합 되어(돼)있는 상태 (산술 연산 먼저쓰고 대입연산이 뒤쪽에 나와야함)
	 * 연산처리 속도가 빨라지므로 사용하는걸 권장함!
	 *  
	 * + - * / % =
	 * += -+ *= /= %=
	 * 
	 * a = a + 3;		=> a += 3;
	 * a = a - 3;   	=> a -= 3; 
	 * a = a * 3; 	 	=> a *= 3;
	 * a = a / 3;		=> a /= 3;
	 * a = a % 3; 		=> a %= 3;
	 * 
	 */
	
	public void method1() {
		int num = 12;
		System.out.println("최초 num : " + num);  // 12
	
		num = num + 3;
		System.out.println("3 증가 시킨 num : " + num); // 15
		
		num += 3;
		System.out.println("3 증가 시킨 num : " + num); // 18
		
		num -= 5;
		
		System.out.println("5 감소 시킨 num : " + num); // 13
		
		num *= 6;
		
		System.out.println("6배 증가시킨 num : " + num); // 78
	
		num /= 2;
		
		System.out.println("2배 감소시킨 num : " + num); // 39
			
		num %= 4;
		System.out.println("최종 num : " + num); // 3
		
		String str = "Hello";
		//str = str + " World";
		str += " World";
		System.out.println(str);
	}
}