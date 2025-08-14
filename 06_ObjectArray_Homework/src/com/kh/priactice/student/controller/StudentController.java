package com.kh.priactice.student.controller;

import com.kh.practice.student.model.vo.Student;

public class StudentController {
	
	
	private Student[] sArr = new Student[5];
	public static final int CUT_LINE = 60;
	
	int total;
	
	public StudentController() {
		sArr[0] = new Student("김길동", "자바", 100);
		sArr[1] = new Student("박길동", "디비", 50);
		sArr[2] = new Student("이길동", "화면", 85);
		sArr[3] = new Student("정길동", "서버", 60);
		sArr[4] = new Student("홍길동", "자바", 20);
	}
	
	
	/*
	 * 접근제한자 반환형 메소드명(){
	 * 
	 * }
	 */
	
	
	public Student[] printStudent() {
		return sArr;
	}
	

	public int sumScore() {
		for (int i = 0; i < sArr.length; i++) {
			total += sArr[i].getScore();
		}
		return total;
	}

	public double[] avgScore() {
		double[] db = new double[2];
		db[0] = sumScore();
		db[1] = sumScore()/(sArr.length);
		return db;
	}
}
