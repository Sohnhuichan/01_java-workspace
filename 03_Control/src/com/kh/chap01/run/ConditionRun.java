package com.kh.chap01.run;

import com.kh.chap01.condition.A_If;
import com.kh.chap01.condition.B_Switch;

public class ConditionRun {
	
	public static void main(String[] args) {
		// System.out.println("아무거나"); // 테스트 전용
		
		A_If a = new A_If();
		//a.method7();
		
		B_Switch b = new B_Switch();
		b.method4();
	}
}
