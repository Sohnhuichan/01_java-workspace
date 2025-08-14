package com.kh.pracrice.list.run;

import java.util.ArrayList;
import java.util.Scanner;

import com.kh.pracrice.list.model.vo.Dog;

public class PuppyRun {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		ArrayList<Dog> list = new ArrayList<Dog>();
		
		System.out.print("몇마리 추가하시겠습니까? : ");
		int num = sc.nextInt();
	
		sc.nextLine();
		
		for (int i = 0; i < num-1; i++) {
			System.out.print(i + 1 + "번쨰 강쥐 이름 입력 : ");
			String name = sc.nextLine();

			System.out.print(i + 1 + "번쨰 강쥐 나이 입력 : ");
			int age = sc.nextInt();
			sc.nextLine();

			System.out.print(i + 1 + "번쨰 강쥐 종 입력 : ");
			String kind = sc.nextLine();

			list.add(new Dog(name, age, kind));

		}

		System.out.print("5번쨰 강쥐 이름 입력 : ");
		String name = sc.nextLine();
		
		System.out.print("5번쨰 강쥐 나이 입력 : ");
		int age = sc.nextInt();
		sc.nextLine();
		
		System.out.print("5번쨰 강쥐 종 입력 : ");
		String kind = sc.nextLine();
		
		list.add(2, new Dog(name, age, kind));
		
		System.out.println("===== 전체 강아지 출력 =====");

		for (Dog d : list) {
			System.out.println(d);
		}
		
		int count = 0;
		for(int i = 0; i < list.size(); i++) {
		if(list.get(i).getName().contains("구")) {
			count++;
		}
		}
		System.out.println("이름에 '구'가 들어간 강주는 총" + count + "마리 입니다.");
	}
}
