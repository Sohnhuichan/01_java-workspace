package com.kh.chap03_map.run;

import java.util.HashMap;
import java.util.Scanner;

public class Map {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
		
		// Hash Map 을 만들어 =? dic
		
		//데이터를 3개 추가
		// baby - 아기 
		// love - 사랑
		// apple - 사과
		HashMap<String, String> dic = new HashMap<String, String>();
		dic.put("baby", "아기");
		dic.put("love", "사랑");
		dic.put("apple", "사과");
		
		
		while(true) {
			System.out.print("찾고싶은단어는 무엇입니까?");
			String eng = sc.nextLine();
			
			
			if(eng.equals("exit")) {
				System.out.println("프로그램을 종료합니다");
				break;
			}
			
			// 영문명(키)를 통해 조회해 맞는것이 있으면 한글(값)을 출력
			// eng값을 가져왔는데 dic 없으면 => 없는단어임 => null값이 kor에 저장
			
			String kor = dic.get(eng);
			if(kor == null) {
				System.out.println(eng + "는 단어입니다.");
			}else {
				System.out.println(eng + "의 뜻은 " + kor + "입니다.");
			}
		}
			
		}
		// 데이터를 3개 추가
		// baby - 아기 
		// love - 사랑
		// apple - 사과
		
		// while 무한반복을 돌리면서
		// 사용자한테 물어봐 => 찾고싶은 단어는?
		// 사용자 : love
		// love의 뜻은 사랑입니다.
		// kiwi는 없는 단어 입니다.
		// 사용처 : exit
		// 프로그램을 종료합니다 끝내는 !! ~~~
	}


