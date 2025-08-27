package com.kh.chap05_constructor.model.vo;

public class User {
		
	    // 클래스 필드부 멤버부 변수 선언
		private String userId;
		private String userPwd;
		private String userName;
		private int age;
		private char gender;
		
		
		
		/*
		 * *생성자
		 * public 클래스명([매개변수1, 매개변수2, ...]) {
		 * 
		 * }
		 * 
		 * 이거 왜써야됨?
		 * * 생성자를 작성하는 목적
		 * 
		 * 1.객체를 성생해주기 위한 목적
		 * 
		 * *생성자 작성시 주의사항
		 * 1. 반드시 생성자명은 클래스명과 동일해야됨(대/소문자 구분) => 안그러면 오류남
		 * 2. 반환형이 존재하지 않음. (만일 반환형을 쓰게 되면 메소드로 인식해버림)
		 * 3. 매개변수 생성자를 명시적으로 작성하게 되면 기본생성자를 JVM이 자동으로 안만들어줌.
		 * 		즉, 어찌됐던간에 기본생성자는 항상 작성하는 습관 들이자
		 * 
		 */
		
		public User() {
			// 기본생성자 (매개 변수가 없는 생성자)
			// System.out.println("테스트");
			// 단지 객체 생성만을 목적으로 할떄 사용
			// 기본생성자를 생략했을 경우 => "JVM"이 자동으로 만들어줬기 떄문에 항상 객체 생성 가능
		}
		
		// 매개변수 생성자
		// 객체 생성과 동시에 전달값들을 매개변수로 받아서 해당 각 필드에 초기화할 목적
		
		public User(String userId, String userPwd, String userName) {
			// setter 메소드 실행시 수행됐던 코드들
			this.userId = userId;
			this.userPwd = userPwd;
			this.userName = userName;
		}
		
		// 전체 매개변수 생성자
		public User(String userId, String userPwd, String userName, int age, char gender) {
			/*
			this.userId = userId;
			this.userPwd = userPwd;
			this.userName = userName;
			*/
		/*
		 * 위와 같이 중복되는 동일한 초기화하는 내용의 생성자가 이미 존재할 경우
		 * this() 생성자 활용 가능
		 * => 같은 클래스 내에 생성자에서 또 다른 생성자를 호출하고자 할 때 사용함
		 * ** 유의사항 : 반드시!! 첫줄에 작성해야됨 위치가 위여야하며, 아래작성시 에러발생
		 */  
			this(userId, userPwd, userName); // this 생성자 => 이렇게 하면 코드 간결하게 쓸수 있음.
			this.age = age;
			this.gender = gender;
		}
		
		public String getUserId() {
			return userId;
		}
		public void setUserId(String userId) {
			this.userId = userId;
		}
		
		public String getUserPwd() {
			return userPwd;
		}
		
		public void setUserPwd(String userPwd) {
			this.userPwd = userPwd;
		}
		
		public String getUserName() {
			return userName;
		}
		
		public void setUserName(String userName) {
			this.userName = userName;
		}
		
		public int getAge () {
			return age;
		}
		
		public void setAge(int age) {
			this.age = age;
		}
		
		public char getGender() {
			return gender;
		}

		public void setGender(char gender) {
			this.gender = gender;
		}
		
		public String information() {
			return "userId: " + userId + ", userPwd: " + userPwd + ", userName : " + userName + ", age : " + age + ", gender : " + gender;
		}
	}
