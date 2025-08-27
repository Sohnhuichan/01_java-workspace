package com.kh.practice.student.view;

import com.kh.practice.student.model.vo.Student;
import com.kh.priactice.student.controller.StudentController;

public class StudentMenu {

	private StudentController ssm = new StudentController();
	
	public StudentMenu() {
		Student[] sArr = ssm.printStudent();
		System.out.println("============학생 정보 출력============");
		// StudentController 에 print Student()의 반환값을 통해 학생 정보입력
		
		for(int i = 0 ; i<sArr.length ; i++) {
			System.out.println(sArr[i].inform());
		}
		
		System.out.println("============학생 성적 출력============");
		
		// StudentController에 avgScore()를 통해 점수 합계와 평균 출력
		System.out.println(ssm.sumScore());// 
		System.out.println(ssm.avgScore()[1]);
				
				
		System.out.println("============성적 결과 출력============");
		
		for(int i = 0 ; i<ssm.printStudent().length ; i++) {
		if( ssm.printStudent()[i].getScore() >= ssm.CUT_LINE) {
				System.out.println(ssm.printStudent()[i].getName() + " 학생은" + "통과입니다.");
			}else {
				System.out.println(ssm.printStudent()[i].getName() + " 학생은" + "재시험 대상입니다.");
			}
		}
		
		// 학생의 점수가 CUT_LINE 미만이면 재시험 대상, 이상이면 통과 출력
		}
}