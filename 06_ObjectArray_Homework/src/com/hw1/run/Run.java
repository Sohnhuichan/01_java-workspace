package com.hw1.run;

import com.hw1.model.vo.Employee;

public class Run {

	public static void main(String[] args) {
			// 객체 배열을 크기 3으로 할당 한 뒤
		
			Employee[] emp = new Employee[3];

			// 0번 인덱스에는 기본생성자를 통해서 객체 생성
			emp[0] = new Employee();
			
			// 1번 인덱스에는 매개변수 6개짜리 생성자를 이용해서 객체 생성
			emp[1] = new Employee(1, "자발개", 21, 'M', "010-8787-5678", "서울 강남구");
			
			// 2번 인덱스에는 매개변수 10개짜리 생성자를 이용하여 객체 생성 후 출력
			emp[2] = new Employee(2, "유재석", "MC", "producer", 23, 'M', 28000000, 0.2, "01012345678", "MBC");
			// 3개의 객체 중 값이 없는 필드에 각각 값을 넣은 뒤 다시 출력(임의로)
			
			for(int i=0; i<emp.length;  i++){
				
				System.out.println("emp["+ i + "] : " + emp[i].information() );
			}
			
			System.out.println("=========================================");
			emp[1].setDept("개발자");
			emp[1].setJob("사장");
			emp[1].setBonusPoint(0.8);
			emp[1].setSalary(19000000);
			
			// emp[0].setEmpNo(0); 초기값이 0아라 넣을필요 없음
			emp[0].setEmpName("너이자디");
			emp[0].setDept("부장");
			emp[0].setJob("디자이너");
			emp[0].setAge(20);
			emp[0].setGender('F');
			emp[0].setSalary(200000000);
			emp[0].setBonusPoint(0.3);
			emp[0].setPhone("010-7777-7777");
			emp[0].setAddress("서울 은평구");
			
			// 직원 각각의 보너스가 적용된 1년 연봉을 계산하여 출력
			int total = 0;
			for(int i=0; i<emp.length;  i++){
				
				System.out.println("emp["+ i + "] : " + emp[i].information() );
			}
			System.out.println("=========================================");
			// 보너스가 적용된 연봉 = (급여 +(급여 *보너스 포인트)) * 12
			for(int i=0; i<emp.length ; i++) {
				System.out.println(emp[i].getEmpName()+"의 연봉 : " + ((int)(emp[i].getSalary()+(emp[i].getSalary()*emp[i].getBonusPoint())*12)));
			}
			
			for(int i =0; i<emp.length; i++) {
				total += ((int)(emp[i].getSalary()+(emp[i].getSalary()*emp[i].getBonusPoint())*12));
			}
			// 3명 직원의 연봉 평균을 구하여 출력
			System.out.println("=========================================");
			System.out.println("직원들의 연봉의 평균 : " + (total / emp.length));
	}
}