package com.kh.chap02_objectArray.run;

import java.util.Scanner;

import com.kh.chap02_objectArray.model.vo.Phone;

public class ObjectArrayRun {

	public static void main(String[] args) {

		int[] arr = new int[3];
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		Phone[] phones = new Phone[3];

		/*
		 * System.out.println(phones);
		 * System.out.println(phones[0]);
		 * phones[0].setName("아이폰");
		 */
		phones[0] = new Phone();  // 생성을 해야지 값을 넣어주는게 가능함
		phones[1] = new Phone("iPhone", "apple", 1300000, "iPhone16");
		phones[2] = new Phone("Galaxy", "Samsung", 1100000, "Galaxy24");
	
		phones[0].setName("googlePhone");
		phones[0].setBrand("google");
		phones[0].setPrice(1850000);
		phones[0].setSeries("XL series");

		int total = 0;
		for (int i=0; i<phones.length; i++) {
			System.out.println(phones[i].information());
			
			total += phones[i].getPrice();
		}
		System.out.println("총가격 : " + total);
		System.out.println("평균가격 : " + total / phones.length);
		
		// 사용자에게 구매하고자 하는 핸드폰명을 입력 받아
		// 해당 휴대폰을 찾은 후에 그 가격이 얼마인지 알려주도록 하는 프로그램
		// 구매하고자 하는 휴대폰 입력:
		// 당신의 구매하고자 하는 휴대폰은 가격은 xx 원 입니다.
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("구매하고자 하는 휴대폰 입력 : ");
		String search = sc.nextLine();
		
		for(int i = 0 ; i<phones.length;i++) {
			if (phones[i].getName().equals(search)) {
				System.out.println("당신의 구매하고자 하는 휴대폰의 가격은 " + phones[i].getPrice() + "원입니다. ");
				break;
			}
		}
	}
}