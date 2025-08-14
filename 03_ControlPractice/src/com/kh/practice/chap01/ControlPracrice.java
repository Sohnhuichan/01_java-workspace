package com.kh.practice.chap01;

import java.util.Scanner;

public class ControlPracrice {

	public void practice1() {

		Scanner sc = new Scanner(System.in);

		int num = 0;
		String menu = "";
		System.out.print("메뉴 번호를 입력하세요 : ");

		num = sc.nextInt();

		switch (num) {
		case 1:
			menu = "입력";
			break;
		case 2:
			menu = "수정";
			break;
		case 3:
			menu = "조회";
			break;
		case 4:
			menu = "삭제";
			break;
		case 7:
			System.out.print("프로그램이 종료됩니다.");
			return; // break; 쓰면 안됌
		default:
			System.out.print("올바른 번호를 입력하시오.");
			return;
		}
		System.out.println(menu + "메뉴 입니다.");
	}
	
	

	public void practice2() {
		Scanner sc = new Scanner(System.in);

		int num = 0;

		System.out.print("숫자를 한개 입력하세요. : ");
		num = sc.nextInt();

		if (num > 0) {
			if (num % 2 == 0) {
				System.out.println("짝수다");
			} else {
				System.out.println("홀수다");
			}
		} else {
			System.out.println("양수만 입력해주세요");
		}
	}

	public void practice3() {

		Scanner sc = new Scanner(System.in);

		int kor = 0;
		int math = 0;
		int eng = 0;

		System.out.println("국어점수 : ");
		kor = sc.nextInt();

		System.out.println("수학점수 : ");
		math = sc.nextInt();

		System.out.println("영어점수 : ");
		eng = sc.nextInt();

		int sum = (kor + math + eng);
		int avg = (sum / 3);

		if (avg >= 60 && kor >= 40 && math >= 40 && eng >= 40) {
			System.out.println("국어 : " + kor);
			System.out.println("수학 : " + math);
			System.out.println("영어점: " + eng);
			System.out.println("합계: " + sum);
			System.out.println("평균: " + avg);
			System.out.println("축하합니다, 합격입니다!");
		} else {
			System.out.println("불합격 입니다.");
		}
	}

	public void practice4() {

		Scanner sc = new Scanner(System.in);

		int month = 0;
		String weather = "";

		System.out.print("1~12 사이의 정수 입력 : ");
		month = sc.nextInt();

		switch (month) {
		case 3:
		case 4:
		case 5:
			weather = "봄";
			break;

		case 6:
		case 7:
		case 8:
			weather = "여름";
			break;

		case 9:
		case 10:
		case 11:
			weather = "가을";
			break;

		case 12:
		case 1:
		case 2:
			weather = "겨울";
			break;
		default:
			System.out.println(month + "월은 잘못 입력된 달입니다.");
			return;
		}
		System.out.println(month + "월은 " + weather + "입니다.");
	}

	/* public void practice5() {

		Scanner sc = new Scanner(System.in);

		String userName = "";
		String pw = "";

		System.out.print("아이디 : ");
		userName = sc.nextLine();

		System.out.print("비밀번호 : ");
		pw = sc.nextLine();

		if (userName.equals("myId") && pw.equals("myPassword12")) {
			System.out.println("로그인 성공");
		} else if (userName.equals("myId")) {
			System.out.println("비밀번호가 틀렸습니다.");
		} else if (pw.equals("myPassword12")) {
			System.out.println("아이디가 틀렸습니다.");
		} else {
			System.out.println("아이디가 틀렸습니다.");
		}
	} */
	
	// 깔끔한풀이
	
	public void practice5() {
		
		// 스캐너 생성
		Scanner sc = new Scanner(System.in);
		
		// 아이디,비밀번호 정하기
		String id = "myId";
		String pwd = "myPassword12";
		
		System.out.print("아이디 : ");
		String userId = sc.nextLine();
		
		System.out.print("비밀번호 : ");
		String userPwd = sc.nextLine();
		
		String result = "";
		
		if(id.equals(userId)) {    // 아이디가 같을 경우
			if(pwd.equals(userPwd)) {  // 비밀번호도 같을 경우
				result = "로그인 성공";
			}else{ 
				result = "비밀번호가 틀렸습니다."; // 아이디는 맞았지만 비밀번호가 틀림
		}else{
			result = "아이디가 틀렸습니다.";
		}
	}
		System.out.println(result);
}


	public void practice6() {

		Scanner sc = new Scanner(System.in);
		String athr = "";
		System.out.print("권한을 확인하고자 하는 회원 등급 : ");
		athr = sc.nextLine();

		switch (athr) {
		case "관리자":
			System.out.print("회원관리, 게시글 관리");
			;
		case "회원":
			System.out.print("게시글 작성, 댓글작성");
		case "비회원":
			System.out.print("게시글 조회");
			return;
		}
		System.out.println(athr);

	}
	/*
	public void practice7() {

		Scanner sc = new Scanner(System.in);

		double height = 0;
		double weight = 0;

		System.out.print("키(m)를 입력해 주세요. : ");
		height = sc.nextDouble();

		System.out.print("몸무게(kg)을 입력해 주세요. : ");
		weight = sc.nextDouble();

		double bmi = (weight / (height * height));

		if (bmi < 18.5) {
			System.out.println("BMI 지수 : " + bmi);
			System.out.println("저체중");
		} else if (bmi < 23) {
			System.out.println("BMI 지수 : " + bmi);
			System.out.println("정상체중");
		} else if (bmi < 25) {
			System.out.println("BMI 지수 : " + bmi);
			System.out.println("과체중");
		} else if (bmi < 30) {
			System.out.println("BMI 지수 : " + bmi);
			System.out.println("비만");
		} else if (bmi >= 30) {
			System.out.println("BMI 지수 : " + bmi);
			System.out.println("고도 비만");
		}
	}*/
	
	public void practice7() {
		// 1 . 스캐너 생성
		Scanner sc = new Scanner(System.in);
		
		// 2. 키, 몸무게 입력
		System.out.println("키 : ");
		double height = sc.nextDouble();
		
		System.out.println("몸무게 : ");
		double weight = sc.nextDouble();
		
		// 3. BMI = 몸무게/ (키(m) * 키(m)) 지수 구하기
		double bmi = weight / (height * height);
		
		System.out.println("BMI 지수 : " + bmi);
		
		
		String result = "";
		
		
		if (bmi < 18.5) {
			result = "저체중";
		} else if (bmi < 23) {
			result = "정상체중";
		} else if (bmi < 25) {
			result = "과체중";
		} else if (bmi < 30) {
			result = "비만";
		} else if (bmi >= 30) {
			result = "고도비만";
		}
		System.out.println(result);
	}

/*	public void practice8() {

		Scanner sc = new Scanner(System.in);

		int num1 = 0;
		int num2 = 0;

		System.out.print("피연산자1 입력: ");
		num1 = sc.nextInt();

		System.out.print("피연산자2 입력 : ");
		num2 = sc.nextInt();

		sc.nextLine();

		System.out.print("연산자를 입력(+,-,*,/,%) : ");
		char cal = sc.nextLine().charAt(0);

		if (num1 > 0 && num2 > 0) {
			if (cal == '+') {
				System.out.print(num1 + " + " + num2 + " = " + (num1 + num2));
			} else if (cal == '-') {
				System.out.print(num1 + " - " + num2 + " = " + (num1 - num2));
			} else if (cal == '*') {
				System.out.print(num1 + " * " + num2 + " = " + (num1 * num2));
			} else if (cal == '/') {
				System.out.print(num1 + " / " + num2 + " = " + (num1 / num2));
			} else if (cal == '%') {
				System.out.print(num1 + " % " + num2 + " = " + (num1 % num2));
			}
		} else {
			System.out.print("잘못 입력하셨습니다. 프로그램을 종료합니다.");
		}

	}
	*/
	
	public void practice8() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("피연산자 1 입력 : ");
		int num1 = sc.nextInt();
		
		System.out.print("피연산자 2 입력 : ");
		int num2 = sc.nextInt();
		
		sc.nextLine(); // 버퍼에 남아있는 엔터 제거 코드 추가
		
		System.out.print("연산자 입력 (+, -, *, /, %) : ");
		char op = sc.nextLine().charAt(0);
		
		int result = 0;
		
		if(num1 > 0 && num2 > 0 ) { // 둘다 양수
		switch(op) {
		case '+': result = num1 + num2; break;
		case '-': result = num1 - num2; break;
		case '*': result = num1 * num2; break;
		case '/': result = num1 / num2; break;
		case '%': result = num1 % num2; break;
		default : System.out.println("잘못 입력했다. 프로그램 종료함."); return;
			}
		}else { // 양수가 아닌게 있음
			System.out.println("잘못 입력했습니다. 양수만 입력하십시오.");
		}
		
		System.out.printf("%d %c %d = %d", num1, op, num2, result);
	}
/*
	public void practice9() {

		Scanner sc = new Scanner(System.in);

		System.out.print("중간 고사 점수 : ");
		int mid = sc.nextInt(); // 중간
		double midT = mid * 0.2;

		System.out.print("기말 고사 점수 : ");
		int fin = sc.nextInt(); // 기말
		double finT = mid * 0.3;

		System.out.print("과제 점수 : ");
		int att = sc.nextInt(); // 출석
		double attT = mid * 0.2;

		System.out.print("출석 회수 : ");
		int ass = sc.nextInt(); // 과제
		double assT = mid * 0.3;
		
		if

		((att < (20 * 0.7))) {
			System.out.println("중간 고사 점수(20) : " + midT);
			System.out.println("기말 고사 점수(30) : " + finT);
			System.out.println("과제 점수(30) : " + assT);
			System.out.println("출석 점수(20) : " + attT);
			System.out.println("총점 : " + (midT + finT + assT + attT));
			System.out.println("[출석회수 부족" + "(" + att + "/20)]");

		} else if ((midT + finT + attT + assT) < 70 && (att < 0.7 * (20 * 0.7))) {
			System.out.println("중간 고사 점수(20) : " + midT);
			System.out.println("기말 고사 점수(30) : " + finT);
			System.out.println("과제 점수(30) : " + assT);
			System.out.println("출석 점수(20) : " + attT);
			System.out.println("총점 : " + (midT + finT + assT + attT));
			System.out.println("Fail [점수미달] ");

		} else if ((midT + finT + attT + assT) >= 70 && (att >= (20 * 0.7))) {
			System.out.println("중간 고사 점수(20) : " + midT);
			System.out.println("기말 고사 점수(30) : " + finT);
			System.out.println("과제 점수(30) : " + assT);
			System.out.println("출석 점수(20) : " + attT);
			System.out.println("총점 : " + (midT + finT + assT + attT));
			System.out.println("PASS");
		} else {
			System.out.println("중간 고사 점수(20) : " + midT);
			System.out.println("기말 고사 점수(30) : " + finT);
			System.out.println("과제 점수(30) : " + assT);
			System.out.println("출석 점수(20) : " + attT);
			System.out.println("총점 : " + (midT + finT + assT + attT));
			System.out.println("Fail [점수미달] ");
		}
	}
*/
		
	
	//깔끔한 풀이
	public void practice9() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("중간고사 점수 : ");
		double midScore = sc.nextInt();
		
		System.out.print("기말고사 점수 : ");
		double finScore = sc.nextInt();
		
		System.out.print("과제 점수 : ");
		double hwScore = sc.nextInt();
		
		System.out.print("출석 : ");
		double atScore = sc.nextInt();
		
		System.out.println("================= 결과 =================");
	
		if(atScore < 15) { // 출석에서 탈락
			System.out.println("Fail [출석 회수 부족 (" + (int)atScore + "/20)]");
			return;
		}else { // 출석은 됌 
			
			/*
			 * 중간고사 점수 (20) : 16.0
			 * 기말고사 점수 (30) : 27.0
			 * 과제제출 점수 (30) : 15.0
			 * 출석횟수 점수 (20) : 15.0
			 * 총점 : 73.0
			 */ 
			
			// midScore = midScore * 0.2; => 복합대입연산자
			 midScore *= 0.2;
			 finScore *= 0.3;
			 hwScore *= 0.2;
			 
			 double sumScore = midScore + finScore + hwScore + atScore;
			 
			 System.out.println("중간 고사 점수(20) : " + midScore);
			 System.out.println("기말 고사 점수(30) : " + finScore);
			 System.out.println("과제 점수(30) : " + hwScore);
			 System.out.println("출석 점수(20) : " + atScore);
			 System.out.println("총점 : " + sumScore );
			 
			 // 점 이상 : PASS, 70점 미만 : Fail
			 if(sumScore >= 70) {
				 System.out.println("PASS");
			 }else {
				 System.out.println("FAIL");
			 }
		}
	}
	public void practice10() {
		Scanner sc = new Scanner(System.in);

		int select = 0;
		System.out.println("실행할 기능을 선택하세요.");
		System.out.println("1. 메뉴 출력");
		System.out.println("2. 짝수/홀수");
		System.out.println("3. 합격/불합격");
		System.out.println("4. 계절");
		System.out.println("5. 로그인");
		System.out.println("6. 권한 확인");
		System.out.println("7. BMI");
		System.out.println("8. 계산기");
		System.out.println("9. P/F");
		System.out.println("선택 : ");
		select = sc.nextInt();

		switch (select) {
		case 1:
			practice1();
			break;
		case 2:
			practice2();
			break;
		case 3:
			practice3();
			break;

		case 4:
			practice4();
			break;

		case 5:
			practice5();
			break;

		case 6:
			practice6();
			break;

		case 7:
			practice7();
			break;

		case 8:
			practice8();
			break;

		case 9:
			practice9();
			break;
			
		default : System.out.println("그런거 없다.");
		}
	}
}
