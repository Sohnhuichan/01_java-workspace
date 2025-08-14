package com.kh.chap02_objectArray.run;

import java.util.Scanner;

import com.kh.chap02_objectArray.model.vo.Phone;

public class ArrayForEach {

	public static void main(String[] args) {
	
		int[] arr = {10, 20, 30};
		
		// for each 문(향상 된 for문/ 개선된 for문)
		// 배열 또는 컬렉션과 함께 사용됨
		// 배열 또는 컬렉션의 0번 인덱스부터 마지막 인덱스까지 순차적으로 모두 접근할 목적일 때
		
		/*
		 * [표현법]
		 * for(순차적으로 접근할 값을 담을 변수 선언 : 순차적으로 접근할 배열명 또는 컬렉션 명){
		 *		반복적으로 실행할 내용 
		 * }
		 * 
		 * 
		 * => for문 몇번 돌아요? 배열 또는 컬렉션의 크기 만큼 돕니다...
		 * 
		 * 처음부터 마지막까지 선언을 할때만 사용 가능
		 */
		for(int value:arr) { // value = arr[0] => value = arr[1] => value = arr[2] 끝남
			System.out.println(value);
		}
		
		// 객체 배열만 생성
		Phone[] phones = new Phone[3];
		
		// 객체 생성
		phones[0] = new Phone("galaxy" , "Samsung", 1100000, "GalaxyS24");
		phones[1] = new Phone("iPhone", "apple", 1300000, "iPhone16");
		phones[2] = new Phone("pixel", "google", 1800000, "PixelXL");
	
		System.out.println(phones[0].information());
		phones[2].setPrice(50000);
		System.out.println(phones[2].information());
		
		int total= 0;
		for(Phone p : phones) { // p = phones[0] => p = phones[1] => p = phones[2]
			System.out.println(p.information());
			total += p.getPrice();
			System.out.println("총 합계 : " + total);
			System.out.println("평균가 : " + total / phones.length);
		}
		
		// 구매하고자 하는 휴대폰 : 
		// 당신이 구매하고자 하는 휴대폰은 xx 원 입니다.
		
		Scanner sc  = new Scanner(System.in);
		
		System.out.print("구매하고자 하는 휴대폰 : ");
		String search = sc.nextLine();
		
		for(Phone p : phones) {
			if(p.getName().equals(search)) {
				System.out.print("당신이 구매하고자 하는 휴대폰은 " + p.getPrice() + "원 입니다.");
				break;
			}
		}
	}
}