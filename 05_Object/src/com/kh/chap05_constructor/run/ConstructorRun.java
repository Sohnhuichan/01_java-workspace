package com.kh.chap05_constructor.run;

import com.kh.chap05_constructor.model.vo.User;

public class ConstructorRun {

		public static void main(String[] args) {
			
			// 1. 기본생성자로 객체 생성
			User u1 = new User();
			System.out.println(u1.information());
			
			// 각 필드에 JVM의 초기값이 담겨있음
			
		/*
			User u2  = new User();
			
			u2.setUserId("user02");
			u2.setUserPwd("pass02");
			u2.setUserName("snapDragon");
			
			
			System.out.println(u2.infomration());
		*/
			
		// 회원가입시 필수 입력사항만 받는다면?
		User u2 = new User("user02","pwd02", "주몽");
			System.out.println(u2.information());
			
		// 그럼 setter를 안만들어도 되지 않을까? =? 아님 데이터를 바꾸기 위해선 만들어줘야함
			u2.setUserName("대소"); // 개명
			System.out.println(u2.information());
			
			// getter는...?
			// 아이디를 까먹은 경우에는 아이디만 보여줘야함
			System.out.println(u2.getUserId());
			
			
			
			// 3. 매개변수 5개짜리 생성자를 객체 생성
			// 출력
			User u3 = new User("Jumong", "ilguk","송일국",27,'남');
			
			System.out.println(u3.information());
		}
	}
