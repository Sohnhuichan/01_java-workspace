package com.kh.practice.api.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

import com.kh.practice.api.model.vo.Book;



public class BookController {
	
	

	Book bk = new Book();
	// private 접근제한자로 크기 5의 Book 객체 배열 생성
	// 각각의 인덱스에 접근하여 샘플 데이터 넣어서 객체 생성
	/*	Date date1 = new Date(2023 - 1900, 06 -1, 14); 
	Date date2 = new Date(2023 - 1900, 05 -1, 11);
	Date date3 = new Date(2020 - 1900, 04 -1, 25);
	Date date4 = new Date(2015 - 1900, 01 -1, 01);
	Date date5 = new Date(2022 - 1900, 12 -1, 25); 

	


	    Date date1 = new Date(2023 - 1900, 6 - 1, 14); // June 14, 2023
	    Date date2 = new Date(2023 - 1900, 5 - 1, 11); // May 11, 2023
	    Date date3 = new Date(2020 - 1900, 4 - 1, 25); // April 25, 2020
	    Date date4 = new Date(2015 - 1900, 1 - 1, 1); // January 1, 2015
	    Date date5 = new Date(2022 - 1900, 12 - 1, 25); // December 25, 2022

	    private Book[] bkArr = new Book[6];{
	        new Book("자바의정석", "차은우", "나무", date1, 10000);
	        new Book("여러분 파이팅", "차은우", "사과", date2, 20000);
	        new Book("문동은", "차은우", "오렌지", date3, 35000);
	        new Book("장원영", "차은우", "키위", date4, 70000);
	        new Book("시연썜", "차은우", "바나나", date5, 80000);
	    };
	    */
	
	private Book[] bkArr = new Book[6];
	{
	bkArr[0]=new Book("자바의정석","차은우","나무",new Date(2023 - 1900, 05 -1, 11) ,10000); /* 필드부 자리라 중괄호 넣어줘야함 */
	bkArr[1]=new Book("여러분 파이팅","차은우","사과",new Date(2023 - 1900, 05 -1, 11),20000);
	bkArr[2]=new Book("문동은","차은우","오렌지",new Date(2020 - 1900, 04 -1, 25),35000);
	bkArr[3]=new Book("장원영","차은우","키위",new Date(2015 - 1900, 01 -1, 01),70000);
	bkArr[4]=new Book("시연썜","차은우","바나나",new Date(2022 - 1900, 12 -1, 25),80000);
	}
	// 1. 도서 전체 출력 기능 메소드
		
	public void printAll() {

		// list에 담긴 전체 Book객체의 정보 출력하는 구문 작성하시오.
		// 1) for loop문 방법
		for (int i = 0; i < bkArr.length; i++) {
			if(bkArr[i] != null) {
				System.out.println(bkArr[i].toString());
			}
		}
		// 2) for each문 방법 (향상된 for문)
		try{
			for(Book a : bkArr){ 
			System.out.println(a.toString());
			}
		}

			catch(NullPointerException e){
				
			}
		}

	

	public void insertBook(String newTitle, String newAuthor, String newPublisher, String newDate, String newPrice) {
				int price = Integer.parseInt(newPrice);
				
				StringTokenizer stn = new StringTokenizer(newDate, "-");
				
				int year = Integer.parseInt(stn.nextToken());
				int month = Integer.parseInt(stn.nextToken());
				int date = Integer.parseInt(stn.nextToken());
				
				Date nDate = new Date(year -1900, month-1, date);
				
				String[] arr = newDate.split("-");
				
				int yearArr = Integer.parseInt(arr[0]);
				int monthArr = Integer.parseInt(arr[1]);
				int dateArr = Integer.parseInt(arr[2]);
				
				Date DateArr = new Date(yearArr, monthArr, dateArr);
						
		}

	public void printBookPublishDate(){
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일 출간");
		System.out.println(sdf.format(.get));
	}
	public void searchBook(String searchTitle) {
		for(int i = 0; i< bkArr.length; i++) {
			if(String.valueOf(bkArr[i]).contains(searchTitle)) {
				System.out.println(bkArr[i]);
				
				
				for(Book b : bkArr ) {
					if(String.valueOf(bkArr[i]).contains(searchTitle)) {
						System.out.println(bkArr[i]);
					}
				}
			}
		}
	}
	

			
	public void insertBook(String newTitle, String newAuthor, String newPublisher, String newDate, String newPrice) {
		        // 1. 매개변수로 전달받은 newPrice값 ==> String --> int로 변환 작업 (int price라는 변수에 담으시오)
		        // "20000" --> 20000
				int price = Integer.parseInt(newPrice);
				
				// 2. 매개변수로 전달받은 newDate값 ==> String --> Date로 변환 작업 (Date publishDate에 담으시오)

				// '-'를 구분자로 StringTokenizer를 이용하여 문자열 분리 후 각각 년,월,일 을 Date에 적용
				
				// 1) StringTokenizer를 이용한 방법
				// 1_1) StringTokenizer를 이용하여 먼저 "2020-07-01" 을 각각 문자열로	 분리("2020", "07", "01")
				StringTokenizer stn = new StringTokenizer(newDate, "-");
				
				// 1_2) 각 분리된 문자열들을 매번 뽑아서 int 변수들에 담기
				int year= Integer.parseInt(stn.nextToken());
				int month = Integer.parseInt(stn.nextToken());
				int day = Integer.parseInt(stn.nextToken());
				// 1_3) year, month, date 가지고 Date객체 생성하기
				Date nDate = new Date(year - 1900, month - 1, day);
				
				
				// 2) split 메소드를 이용한 방법
		
				
				// 2_1) split 메소드를 이용하여 먼저 "2020-07-01" 을 각각 문자열로 분

				String[] nDateArr =newDate.split("-");
				
				
				// 2_2) 각 분리된 문자열들이 담겨있는 해당 배열에 인덱스에 접근해서
				
			
				
				int yearArr = Integer.parseInt(nDateArr[0]);
				int monthArr = Integer.parseInt(nDateArr[1]);
				int dayArr = Integer.parseInt(nDateArr[2]);
					
				// 2_3) year, month, date 가지고 Date객체 생성하기
				Date ArrDate = new Date(yearArr - 1900, monthArr - 1, dayArr);
																				
				
				// 3. 나머지 전달받은 값들을(과) 위에서 변환작업을 해준 price와 date값을 가지고
				// Book클래스의 매개변수 생성자를 통해 생성
				
				bkArr[bkArr.length-1] = new Book(newTitle, newAuthor, newPublisher, nDate, price);
	}
			
	// 3. 도서 출간일 출력 기능 메소드
	public void printBookPublishDate() {
	// 새로 입력받은 도서 (6번째 도서)의 출간일 출력
		
		System.out.println(bkArr[bkArr.length-1].getPublishDate());
		// "xxxx년 xx월 xx일 출간" 과 같은 패턴으로 출력
		
		
		// SimpleDateFormat을 이용하여 출력
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일");
		
		String newDate = sdf.format(bkArr[bkArr.length-1].getPublishDate());
		System.out.println(newDate + " 출간");
	}
	
	// 4. 도서 검색 기능 메소드
	public void searchBook(String searchTitle) {
		// 도서 리스트를 전체적으로 조회하면서 (for문 이용)
		
		// 전달받은 검색명을 포함(HINT : String클래스의 contains메소드 활용 한!! 도서들 전체 출력
		
		// 1) for loop문 방법
		for(int i = 0 ; i <  bkArr.length; i++) {
			if(String.valueOf(bkArr[i]).contains(searchTitle))
				System.out.println(bkArr[i]);
		}
		
		// 2) for each문 방법 (향상된 for문)
		
		for (Book a : bkArr) {
			if (String.valueOf(a).contains(searchTitle)) 
				System.out.println(a);
				
		}
	}
}