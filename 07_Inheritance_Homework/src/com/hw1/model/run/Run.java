package com.hw1.model.run;

import java.util.Scanner;

import com.hw1.model.vo.Employee;
import com.hw1.model.vo.Person;
import com.hw1.model.vo.Student;

public class Run {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 3명의 학생 정보를 기록할 수 있게 객체 배열 할당 (Student[])
		Student[] std = new Student[3];

		// 위의 사용 데이터 참고하여 3명의 학생 정보 초기화
		std[0] = new Student("홍길동", 20, 178.2, 70.0, 1, "정보시스템공학과");
		std[1] = new Student("김말동", 21, 187.3, 80.0, 2, "경영학과");
		std[2] = new Student("강개순", 23, 189.0, 80.0, 4, "정보시스템공학과");

		// 위의 학생 정보 모두 출력

		for (int i = 0; i < std.length; i++) {
			System.out.println(std[i].toString());
		}

		// 최대 10명의 사원 정보를 기록할 수 있게 배열을 할당 (Employee[])

		Employee[] emp = new Employee[10];

		Scanner sc = new Scanner(System.in);
		int count = 0;
		
		// 사원들의 정보를 키보드로 계속 입력 받고 → while(true) 무한 반복문을 통해
		while (true) {
			
			System.out.print("이름 : ");
			String name = sc.nextLine();

			System.out.print("나이 : ");
			int age = sc.nextInt();

			System.out.print("신장 : ");
			double height = sc.nextDouble();

			System.out.print("몸무게 : ");
			double weight = sc.nextDouble();

			System.out.print("급여 : ");
			int salary = sc.nextInt();

			sc.nextLine();

			System.out.print("부서 : ");
			String dept = sc.nextLine();

			emp[count] = new Employee(name, age, height, weight, salary, dept);
			count++;
			
			System.out.println("더입력 하시겠습니까? ");
			char yn = sc.nextLine().charAt(0);
			// 입력받은 정보들을 가지고 매개변수 생성자를 이용하여 객체 배열에 객체 생성
			// 한명씩 추가 될때마다 카운트함
			 if (yn == 'N' || yn == 'n') {
				System.out.println("그만 입력합니다.");
				break;
			} 
		}
		for (int i = 0; i < count; i++) {
			System.out.println(emp[i].toString());
			
		}
	}
}
