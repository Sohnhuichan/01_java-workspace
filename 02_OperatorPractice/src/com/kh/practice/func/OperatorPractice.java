package com.kh.practice.func;

import java.util.Scanner;

public class OperatorPractice {
	public void practice1() {
	
		System.out.print("정수 : ");
		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		String result = (num > 0) ? "양수다" : "양수가 아니다";
		
		System.out.println(result);
	}
	
	public void practice2() {
		
		System.out.print("정수 : ");
		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
				
		String result = (num > 0) ? "양수이다" : (num == 0 ) ? "0이다" :"음수다";
		System.out.println(result);
	}
	
	public void practice3() {
		
		System.out.println("정수 : ");
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		String result = (num % 2 == 0) ? "짝수다" : "홀수다";
		
		System.out.println(result);
			
	}
	
	public void practice4() {
		
		System.out.println("인원 수 : ");
		System.out.println("사탕 개수 : ");

		Scanner sc = new Scanner(System.in);	
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		
		int num3 = num2 / num1;
		int num4 = num2 % num1;
		
		System.out.println("1인당 사탕 개수 : " + num3);
		System.out.println("남는 사탕 개수 : " + num4);
		
	}
	
	public void practice5() {
		
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("이름 : ");
		System.out.println("학년(숫자만) : ");
		System.out.println("반(숫자만) : ");
		System.out.println("번호(숫자만) : ");
		System.out.println("성별(M/F) : ");
		System.out.println("성적(소수점 아래 둘쨰지리까지) : ");
		
		String name = sc.nextLine();
		int grade = sc.nextInt();
		int classroom = sc.nextInt();
		int number = sc.nextInt(); 
		sc.nextLine();
		char ch = sc.nextLine().charAt(0);
		String gender = ((ch == 'M' ) || (ch == 'm')) ? "남학생" : ((ch == 'F') || (ch == 'f')) ? "여학생" : "M 과 f중 하나만 입력하시오";
		double score = sc.nextDouble();
		
		String scoreS = String.format("%.2f", score);
		
		System.out.println(grade + "학년 " + classroom + "반 " + number + "번 " + name + " " +  gender  + "의 성적은 " +  scoreS + "이다.");
		// System.out.printf("%d학년 %d반 %d번 %s %s의 성적은 %.2f 이다.", grade , classroom, number, gender, score); 에러해결중
		
		
	}
	
	public void practice6() {
		/* 내풀이
		Scanner sc = new Scanner(System.in);
		System.out.print("나이 : ");
		int range = sc.nextInt();
		
		String age = (range > 19) ? "성인" : ((range <= 19 ) && (range > 13)) ? "청소년" : "어린이" ;  //삼항 연산자는 왜 항상 String 인지
		System.out.print(age);
		*/
		
		/*
		 * 메소드 명 : public void practice6(){}
			나이를 키보드로 입력 받아 어린이(13세 이하)인지, 청소년(13세 초과 ~ 19세 이하)인지,
			성인(19세 초과)인지 출력하세요.

			ex.
			나이 : 19
			청소년
		 */
		
		// 선생님풀이
		Scanner sc = new Scanner(System.in);
		
		System.out.println("나이 : ");
		int age = sc.nextInt();
		String result = (age <= 19) ? "어린이" : (age > 19 ) ? "청소년" : "어린이" ;  //삼항 연산자는 왜 항상 String 인지
		System.out.print(age);
		sc.close();
	}
	
	public void practice7() {
		// 내 풀이
		/* Scanner sc = new Scanner(System.in);
		
		System.out.println("국어 : ");
		System.out.println("영어 : ");
		System.out.println("수학 : ");
		
		int korean = sc.nextInt();
		int english = sc.nextInt();
		int math = sc.nextInt();
		int average = (korean + english + math) / 3;
		String result =  (average >= 60) ? "합격" : "불합격" ;
		
		System.out.println("합계 :  " + (korean + english + math));
		System.out.println("평균 ㅣ " + (korean + english + math)/3);
		System.out.println(result); */
		
		/*
		 * 메소드 명 : public void practice7(){}
			국어, 영어, 수학에 대한 점수를 키보드를 이용해 정수로 입력 받고,
			세 과목에 대한 합계(국어+영어+수학)와 평균(합계/3.0)을 구하세요.
			세 과목의 점수와 평균을 가지고 합격 여부를 처리하는데
			세 과목 점수가 각각 40점 이상이면서 평균이 60점 이상일 때 합격, 아니라면 불합격을 출력하세요.

			ex.
			국어 : 60
			영어 : 80
			수학 : 40
			합계 : 180
			평균 : 60.0
			합격
		 */
		
				// 선생님풀이
		 		Scanner sc = new Scanner(System.in);
		
				System.out.println("국어 : ");
				int kor = sc.nextInt();
				
				System.out.println("영어 : ");
				int eng = sc.nextInt();
				
				System.out.println("수학 : ");
				int math = sc.nextInt();
				
				int sum = kor + eng + math;
				double avg = sum / 3.0 ;
				
				String result =  (kor >= 40) && (eng >= 40) && (math >= 40) && (avg >= 60) ? "합격" : "불합격" ;
				System.out.print(result);
	}
	
	public void practice8() {
		// 내풀이
	/*	Scanner sc = new Scanner(System.in);
		System.out.print("주민번호를 입력하세요(-포함) : ");
		
		char id = sc.nextLine().charAt(7); //char로 받으면 char 로 남는거 아닌가요?
		String gender = (id % 2 == '1' ) ? "남자" : "여자" ;  // 무조건 String 써야하는지 삼항연산자는
	
		System.out.println(gender); */
		
		/*
		 * 문제명
		 * 메소드 명 : public void practice8(){}
			주민번호를 이용하여 남자인지 여자인지 구분하여 출력하세요.
	
			ex.
			주민번호를 입력하세요(- 포함) : 132456-2123456
			여자
		 */
		
		//선생님 풀이
		
		Scanner sc = new Scanner(System.in);
		System.out.print("주민번호를 입력하세요(-포함) : ");
		String rrn = sc.nextLine(); // rrn regidence registered number 주민번호 약자
	
		char gender = rrn.charAt(7);
		String result = (gender == '1') ? "남자" : "여자"; // char 이기 무조건 떄문에 ''안에 넣어야함
		
		System.out.print(result);
	}
	
	
	public void practice9() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수1 : ");
		System.out.println("정수2 : ");
		System.out.println("입력 : ");
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int num3 = sc.nextInt();
		boolean comparison = ((num3 <= num1) || (num3 > num2)) == true;
		
		System.out.print(comparison);
	}
	
	public void practice10() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("입력1 : ");
		System.out.println("입력2 : ");
		System.out.println("입력3 : ");
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int num3 = sc.nextInt();
		
		boolean same = ((num1 == num2 ) && (num2 == num3)) == true;
		
		System.out.print(same);
	}
	
	public void practice11() {
		/* 내풀이
		Scanner sc = new Scanner(System.in);
		
		System.out.println("A사원의 연봉 : ");
		System.out.println("B사원의 연봉 : ");
		System.out.println("C사원의 연봉 : ");
		
		int salary1 = sc.nextInt();
		int salary2 = sc.nextInt();
		int salary3 = sc.nextInt();
		
		double incentive1 = salary1 * 0.4; 
		double incentive2 = salary2 * 0.0;
		double in2centive3 = salary3 * 0.15;
		
		double total3T = salary3 + incentive3;
		
		String total1 = (salary1 + incentive1) > 3000 ? "3000 이상" : "3000 미만"; 
		String total2 = (salary2 + incentive2) > 3000 ? "3000 이상" : "3000 미만"; 
		String total3 = (salary3 + incentive3) > 3000 ? "3000 이상" : "3000 미만"; 
		
		System.out.println("A사원의 연봉/+a : " + salary1 + "/" + (salary1 + incentive1));
		System.out.println(total1);
		System.out.println("B사원의 연봉/+a : " + salary2 + "/" + (salary2 + incentive2));
		System.out.println(total2);
		//System.out.println("C사원의 연봉/+a : " + salary3 + "/" + (salary3 + incentive3));
		System.out.printf("C사원의 연봉/연봉+a : %d/ %.13f\n", salary3 , total3T);
		System.out.println(total3);
		*/
		
		/*
		 * 메소드 명 : public void practice11(){}
		A, B, C 사원의 연봉을 입력 받고 각 사원의 연봉과 인센티브를 포함한 연봉을 계산하여 출력하고
		인센티브 포함 급여가 3000만원 이상이면 “3000 이상”, 미만이면 “3000 미만”을 출력하세요.
		(A 사원의 인센티브는 0.4, B 사원의 인센티브는 없으며, C 사원의 인센티브는 0.15)

		ex.
		A사원의 연봉 : 2500
		B사원의 연봉 : 2900
		C사원의 연봉 : 2600
		A사원 연봉/연봉+a : 2500/3500.0
		3000 이상
		B사원 연봉/연봉+a : 2900/2900.0
		3000 미만
		C사원 연봉/연봉+a : 2600/2989.9999999999995
		3000 미만 
		 */
		
		// 선생님 풀이
		
	Scanner sc = new Scanner(System.in);
		
    System.out.print("A사원의 연봉 : ");
    int income1 = sc.nextInt();
    
    System.out.print("B사원의 연봉 : ");
    int income2 = sc.nextInt();
    
    System.out.print("C사원의 연봉 : ");
    int income3 = sc.nextInt();
    
    double incentive1 = income1 * 1.4;
    double incentive3 = income3 * 1.15; // int 로 한다음 double로 하는것과 double로 바로 가는것은 값차이가 난다.
    
    String result1 = (incentive1 >= 3000) ? "3000만원 이상" : "3000만원 미만";
    String result2 = (income2 >= 3000) ? "3000만원 이상" : "3000만원 미만";
    String result3 = (incentive3 >= 3000) ? "3000만원 이상" : "3000만원 미만";
    
    System.out.println("A 사원의 연봉, 연봉 + a : " + income1 + "/" + incentive1);
    System.out.println(result1);
    System.out.println("B 사원의 연봉, 연봉 + a : " + income2 + "/" + (double)income2);
    System.out.println(result2);
    System.out.println("C 사원의 연봉, 연봉 + a : " + income3 + "/" + incentive3);
    System.out.println(result3);
	}
}

