package com.kh.library.controller;

import java.util.ArrayList;

import com.kh.library.model.vo.Book;

/*
 * BookManager 인터페이스는 다양한 Book 객체들을 핸들링하는 템플릿 기능을 가지고 있다.
 */
public interface BookManager {
	// 무조건 해당 인터페이스에 있는 함수로 BookController.java 구현할 것
	// 인터페이스를 사용하면 서로 다른 클래스가 같은 타입으로 취급.
	void addBook(Book nBook);
    /**
     * 저장된 모든 책 정보를 가져오는 메서드
     * @return 모든 책(Book) 객체를 담은 ArrayList
     * 사용 예: 전체 도서 목록을 화면에 출력할 때
     */
    ArrayList<Book> getAllBook();

    /**
     * 책 번호(bNo)를 기준으로 단일 책 검색
     * @param bNo 검색할 책의 고유 번호
     * @return 해당 번호의 Book 객체, 없으면 null 반환
     * 사용 예: 사용자가 책 번호를 입력하면 해당 책 정보를 보여줄 때
     */
    Book searchBookBybNo(String bNo);

    /**
     * 책 제목(title)으로 검색
     * @param title 검색할 책 제목(일부 포함 가능)
     * @return 제목과 일치하거나 포함된 책 리스트(ArrayList)
     * 사용 예: 사용자가 '코딩'을 입력하면 '코딩 스쿨' 등 관련 책 모두 검색
     */
    ArrayList<Book> searchBookByTitle(String title);

    /**
     * 저장된 도서 중 **책(Book)** 만 검색
     * @return 책 객체만 담긴 ArrayList
     * 사용 예: 잡지를 제외하고 순수 책 목록만 보여줄 때
     */
    ArrayList<Book> onlySearchBook();

    /**
     * 저장된 도서 중 **잡지(Magazine)** 만 검색
     * @return 잡지 객체만 담긴 ArrayList
     * 사용 예: 잡지 목록만 따로 출력할 때
     */
    ArrayList<Book> onlySearchMagazine();

    /**
     * 특정 연도(year)에 발행된 잡지만 검색
     * @param year 검색할 발행 연도
     * @return 해당 연도 잡지 리스트(ArrayList)
     * 사용 예: 2024년 발행된 잡지 목록만 보고 싶을 때
     */
    ArrayList<Book> magazineOfThisYearInfo(int year);

    /**
     * 출판사(publisher) 기준으로 책 검색
     * @param publisher 검색할 출판사 이름
     * @return 해당 출판사의 책 리스트(ArrayList)
     * 사용 예: '나무 출판사'에서 나온 책만 조회하고 싶을 때
     */
    ArrayList<Book> searchBookByPublisher(String publisher);

    /**
     * 가격(price) 기준으로 책 검색
     * @param price 검색할 가격
     * @return 해당 가격과 일치하는 책 리스트(ArrayList)
     * 사용 예: 8500원짜리 책만 조회할 때
     */
    ArrayList<Book> searchBookByPrice(int price);

    /**
     * 저장된 모든 책의 가격 합계 계산
     * @return 전체 책 가격 합계(int)
     * 사용 예: 전체 재고 가격 확인, 통계 계산
     */
    int getTotalPrice();

    /**
     * 저장된 모든 책의 평균 가격 계산
     * @return 전체 책 평균 가격(int, 소수점 없음)
     * 사용 예: 책 가격 평균 통계 확인
     */
    int getAvgPrice();
}
}
