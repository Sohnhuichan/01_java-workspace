package com.kh.chap01_list.part02_mvc.view;

import java.util.ArrayList;
import java.util.Scanner;

import com.kh.chap01_list.part02_mvc.controller.MusicController;
import com.kh.chap01_list.part02_mvc.model.vo.Music;

public class MusicMenu {
	// 전역변수 == 필드부 - 접근제한자 작성 필수
	private Scanner sc = new Scanner(System.in); // 전역변수로 만들어주기
	private MusicController mc = new MusicController();
	
	// 메인화면 : 프로그램 실행시 처음 보여주는 화면
	public void mainMenu() {
	
		while(true) {
			System.out.println("======== Welcome to puertoRico======");
			System.out.println("1. 새로운 곡 추가");
			System.out.println("2. 곡 전체 조회");
			System.out.println("3. 특정곡 삭제");
			System.out.println("4. 특정곡 검색");
			System.out.println("5. 특정곡 수정");
			System.out.println("0. 프로그램 종료");
			
			System.out.print(">> 메뉴 선택 : ");
			int menu = sc.nextInt();
			sc.nextLine(); // 주석제거용
			
			switch(menu) {
			case 1 :
				insertMenu(); break;
			case 2 : 
				selectMusic(); break;
			case 3 :
				deleteMusic(); break;
			case 4 : 	
				searchMusic(); break;
			case 5 : 
				updateMusic(); break;
			case 0 :
				System.out.println("프로그램을 종료합니다. 이용해주셔서 감사합니다.");
				return;
			default :
				System.out.println("메뉴를 잘못 선택했습니다. 다시 선택해주세요.");
			}	
			
		}
	}
	// alt + shift + j
	
	/**
	 * 1. 새로운 곡 추가하는 서브 화면 
	 */
	public void insertMenu() {
		System.out.println("\n======= 새로운 곡 추가 ========");
		
		System.out.print("제목 입력 : ");
		String title = sc.nextLine();
		
		System.out.print("가수 입력 : ");
		String artist = sc.nextLine();
		
		// 야 너가 이거 해봐 => 메소드 호출!!!
		mc.insertMusic(title, artist);
	}
	
	/**
	 * 2. 전체 곡 조회용 서브화면
	 */
	public void selectMusic() {
		
		
		
		System.out.println("\n====== 전체 곡 리스트 ========");
		
		ArrayList<Music> list = mc.selectmusic();
		/* 리스트가 비어있을 떄는 이 for문이 만든다.
		for(int i = 0 ; i<list.size(); i++) {
			System.out.println(list.get(i).toString());
		}*/
		
		if(list.isEmpty() == true) {
			System.out.println("현재 존재하는 곡이 없습니다.");
		}else {
			for(int i = 0; i<list.size(); i++) {
			System.out.println(list.get(i).toString());	
			}
		}
	}
	
	/**
	 * 3. 특정곡 삭제시켜주는 서브 화면
	 */
	public void deleteMusic() {
		System.out.println("\n======== 특정곡 삭제 ========");
		System.out.print("삭제하고자 하는 곡 명 : ");
		String title = sc.nextLine();
		
		int result = mc.deleteMusic(title);
		if(result == 1) { // result == 1 성공!
			System.out.println("성공적으로 삭제 되었습니다.");
		}else {
			System.out.println("삭제할 곡을 찾지 못했습니다.");
		}
	}
	
	/**
	 * 4. 특정곡 검색해주는 서브화면
	 */
	public void searchMusic() {
		
		System.out.println("\n======== 특정 곡 검색 ========");
		
		// 1. 간단버전
		/*System.out.println("검색할 곡 명(키워드만도 가능) : ");
		String keyword = sc.nextLine();

		ArrayList<Music> searchList = mc.searchMusic(keyword); // [] | 뭐라도 담겨있거나
		*/
		
		// 2. 심화버젼
		System.out.println("1) 제목으로 검색");
		System.out.println("2) 가수명으로 검색 ");
	System.out.println(">> 메뉴선택 : ");
		int menu = sc.nextInt();
		sc.nextLine();  // 버퍼제거
		
		
		System.out.print("검색키워드 : ");
		String keyword = sc.nextLine();
		ArrayList<Music> searchList = mc.searchMusic(menu, keyword);
		
		System.out.println("\n=== 검색결과 ===");
		
		if(searchList.isEmpty()) {
			System.out.println("검색된 결과가 없습니다.");
		}else {
			for(int i = 0 ; i <searchList.size(); i++) {
				System.out.println(searchList.get(i));
			}
		}
	}

		
	
	
	
	
	/**
	 * 특정곡 수정해주는 서브화면
	 */
	public void updateMusic() {
		System.out.println("\n====== 특정곡 수정 =====");
		System.out.print("수정할 곡명 : ");
		String title = sc.nextLine();
		
		System.out.print("수정 내용(가수) : ");
		String upArtist = sc.nextLine();
		
		System.out.println("수정 내용(곡명) : ");
		String upTitle = sc.nextLine();
		
		int result = mc.updateMusic(title, upArtist, upTitle);
		
		if(result > 0) {
			System.out.println("성공적으로 수정되었습니다.");
		}else {
			System.out.println("수정할 곡을 찾지 못했습니다.");
		}
	}
}
