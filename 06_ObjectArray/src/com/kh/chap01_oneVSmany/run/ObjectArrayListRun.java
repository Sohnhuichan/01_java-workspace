package com.kh.chap01_oneVSmany.run;

import java.util.ArrayList;
import java.util.Scanner;

import com.kh.chap01_oneVSmany.model.vo.Book;

public class ObjectArrayListRun {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		/*
		ArrayList<Book> list = new ArrayList<Book>();
		list.add(new Book("StarCraft", "Starcraft", 21000, "Starcraft"));
		list.add(new Book("StarCraft", "Starcraft", 21000, "Starcraft"));
		list.add(new Book("StarCraft", "Starcraft", 21000, "Starcraft"));
		list.add(new Book("StarCraft", "Starcraft", 21000, "Starcraft"));
		*/
		
		ArrayList<Book> list = new ArrayList<Book>();
		
		System.out.print("입력할 도서의 개수를 입력하세요: ");
        int count = sc.nextInt();
        sc.nextLine(); // 버퍼 제거 
        
		for(int i=0 ; i< count; i++ ) {
			
			
			System.out.print("도서명 : ");
			String title = sc.nextLine();

			System.out.print("저자명 : ");
			String author = sc.nextLine();

			System.out.print("가격 : ");
			int price = sc.nextInt();

			sc.nextLine(); // buffer 제거
		
			System.out.print("출판사 : ");
			String publisher = sc.nextLine();
			
			list.add(new Book(title, author, price, publisher)); // 추가해줘야함
		}
		for(int i = 0 ; i< count; i++) {
			System.out.println(list.get(i).information());
		}
		System.out.print("검색할 책 제목 : " );
		String search = sc.nextLine();
		
		for(int i= 0 ; i< count; i++) {
		if(search.equals(list.get(i).getTitle())){
			System.out.println(list.get(i).information());
			break;
			}	
		}
	}
}
