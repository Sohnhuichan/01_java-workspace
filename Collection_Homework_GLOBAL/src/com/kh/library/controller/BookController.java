package com.kh.library.controller;



import java.util.ArrayList;

import com.kh.library.model.vo.Book;
import com.kh.library.model.vo.Magazine;
import com.kh.library.run.LibraryRun;

//BookManager 인터페이스 구현
public class BookController implements BookManager  {
	Book mz = new Magazine();
	
		
	@Override
	public void addBook(Book nBook) { // Book nBook =  new Book(bNo, title, author, publisher, price, description)
		 LibraryRun.bList.add(nBook); // 더하기
	}

	@Override
	public ArrayList<Book> getAllBook() { 
		return LibraryRun.bList; // ArrayList<Book> 자료형으로 변환
	}
	
	
	
	@Override
	public Book searchBookBybNo(String bNo) {
		
		Book bs = new Book(null, null, null, null, 0, null); // 초기화 및 리턴값 선언
		
		for(Book sbbn : LibraryRun.bList) {
			if(sbbn.getbNo().equals(bNo)) {
				bs = sbbn;
			}
				
		}
		return bs;
	}

	@Override
	public ArrayList<Book> searchBookByTitle(String title) {
		
		ArrayList<Book> searchBookTitle = new ArrayList<Book>();
		
		for(Book sbt : LibraryRun.bList ) {
			if(sbt.getTitle().contains(title)) {             //LibraryRun.bList.contains(title)) {
				searchBookTitle.add(sbt);
			}
		}
		return searchBookTitle;
	}

	@Override
	public ArrayList<Book> onlySearchBook() {
		
		ArrayList<Book> searchBookList = new ArrayList<Book>();
		
		for(Book b : LibraryRun.bList) {
			if(b instanceof Book) {
				searchBookList.add(b);
			}
		}
		
		return searchBookList;
	}

	@Override
	public ArrayList<Book> onlySearchMagazine() {
		
		ArrayList<Book> searchMagazineList = new ArrayList<Book>();
		
		for(Book b : LibraryRun.bList) {
			if(b instanceof Magazine) {
			searchMagazineList.add(b);	
			}
		}
		
		return searchMagazineList;
	}

	@Override
	public ArrayList<Book> magazineOfThisYearInfo(int year) {
		
		ArrayList<Book> magazineYearInfo = new ArrayList<Book>();
		
		
		for(Book mtyi : LibraryRun.bList) {
			if(mtyi instanceof Magazine) {
			Magazine mtyiDown = (Magazine)mtyi;  // 다형성 형변환을 하기 전에, mtyi 객체가 실제로 Magazine 객체인지 확인
			if(mtyiDown.getYear() == year) {
				magazineYearInfo.add(mtyi);
			}
		}
		}
		
		/*
		for(int i = 0; i< LibraryRun.bList.size(); i++) {
			
			if(LibraryRun.bList.get(i) instanceof Magazine) {
				Magazine magazineDown = (Magazine)LibraryRun.bList.get(i);
				if(magazineDown.getYear() == year) {
					magazineYearInfo.add(magazineDown);
				}
				}
			}*/
		
	
		return magazineYearInfo; 
	}

	@Override
	public ArrayList<Book> searchBookByPublisher(String publisher) {
		
		ArrayList<Book> sbp = new ArrayList<Book>();
		
		/*
		for(Book sbbp : LibraryRun.bList) {
			if(sbbp.getPublisher().contains(publisher)) {
				sbp.add(sbbp);
			}
		}
		*/
		for(int i = 0 ; i < LibraryRun.bList.size(); i++) {
			if(LibraryRun.bList.get(i).getPublisher().contains(publisher)) {
				sbp.add(LibraryRun.bList.get(i));
			}
		}
		
		return sbp;
	}

	@Override
	public ArrayList<Book> searchBookByPrice(int price) {
		
		ArrayList<Book> searchBookPrice = new  ArrayList<Book>();
		
		for(int i = 0 ; i< LibraryRun.bList.size(); i++) {
			if(LibraryRun.bList.get(i).getPrice() <= price) {
				searchBookPrice.add(LibraryRun.bList.get(i));
			}
		}
		return searchBookPrice;
	}

	@Override
	public int getTotalPrice() {
		
		int gtp = 0;
		
		for(int i= 0; i < LibraryRun.bList.size(); i++) {
			gtp += LibraryRun.bList.get(i).getPrice();
		}
	
		return gtp;
	}
		
	@Override
	public int getAvgPrice() {
		int gvp = 0;
		
		for(Book btp : LibraryRun.bList ) {
			gvp += btp.getPrice();
		}
		
		return gvp/LibraryRun.bList.size();
	}
		
}