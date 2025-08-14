package com.kh.chap02_set.part01_hashSet.run;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

import com.kh.chap02_set.part01_hashSet.mdeol.vo.Student;

public class setRun {
	
	public static void main (String[] args) {
	
		// Object equals() => 두 객체의 "주소값"을 비교해서 일치하면 true / 일치하지 않으면 false
		// Object hashCode() => 해당 객체의 "주소값" 을 가지고 10진수 형태로 만들어서 반환
		
		
		// String equals() => 메소드 오버라이딩(재정의) "실제 담긴 문자열"을 가지고 비교해서 일치하면 true / 일치하지 않으면 false 반환
		// String hashCode() => "실제 담긴 문자열"을 가지고 10진수 형태로 만들어서 반환
		
		HashSet<String> hs1 = new HashSet<String>();
		
		 hs1.add("반갑습니다.");
		 hs1.add(new String("반갑습니다."));
		 hs1.add("여러분");
		 hs1.add("안녕하세요");
		 hs1.add(new String("여러분"));
		
		 System.out.println(hs1); // 저장 순서 유지 안됨 ( 인덱스 개념 없음 ), 중복된 데이터 보관 불가

		 HashSet<Student> hs2 = new HashSet<Student>();
		 
		 // 존잘 월드에 3명이 산다고 가정해보자
		 hs2.add(new Student("공유", 43, 100));
		 hs2.add(new Student("차은우", 26, 85));
		 hs2.add(new Student("이제훈", 30, 95));
		 hs2.add(new Student("공유", 43, 100));
		 
		 System.out.println(hs2); // 저장 순서 유지 안됨 (인덱스 개념 없음) / 중복 제거 안됨 => 왜? 동일객체로 판단이 안되고 있어서
		 
		 // HashSet 이라는 공간에 객체가 추가가 될 때마다 동일객체인지 비교
		 // 동일 객체 : equals() 비교시 true일 경우, 각 객체마다 hashCode() 호출 결과가 일치
		 
		 // System.out.println(new Student("공유", 43, 100).hashCode());
		 // System.out.println(new Student("공유",43, 100).hashCode());
	
		 // System.out.println(new Student("공유", 43, 100).equals(new Student("공유", 43, 100)));
	
		 // hs2.get(인덱스);
		 // 인덱스 개념도 없고, get메소드 자체가 정의되어있지 않음 (한 객체만 뽑아올 수 없음)
		 
		 // HashSet에 담긴 모든 객체들에 순차적으로 접근
		 // 1. for문 사용 가능 (단, 향상된 for문만 가능)
		 
		 for(Student s  : hs2) { // s
			 System.out.println(s);
			 
		 }
		 
		 System.out.println("==========================================");
		 // 2. ArrayList에 담아준 다음 ArrayList 반복문 돌려가면서 접근
		 ArrayList<Student> list = new ArrayList<Student>();
		 list.addAll(hs2);
		 
		 // ArrayList 생성과 동시에 통째로 추가하기
		 ArrayList<Student> list2 = new ArrayList<Student>(hs2);
		 for(int i=0; i<list2.size(); i++) {
			System.out.println(list2.get(i)); 
		 }
		 
		 // 근데 이거 왜쓰는걸까
		 // 중복된 데이터가 들어오면 절대 안되는경우 => 근데 거의 안쓰임....
		 
		 System.out.println("======================================");
		 // 3. Iterator 반복차를 이용해서 순차적으로 접근
		 Iterator<Student> it  = hs2.iterator(); 
		 while(it.hasNext()) {
			 Student s = it.next();
			 System.out.println(s);
		 }
		 it.next(); // NoSuchElementException => 더이상 뽑을 요소 없음
	}
}