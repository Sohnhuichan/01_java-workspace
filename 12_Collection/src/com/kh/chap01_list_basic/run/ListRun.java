package com.kh.chap01_list_basic.run;

import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.kh.chap01_list_basic.model.vo.Music;

public class ListRun {
	
	
	/*
	 * * 컬렉션이란?
	 *   자료구조 개념이 내장되어 있는 클래스로 자바에서 제공하는 "자료구조"를 담당하는 "프레임워크"이다.
	 * 	 
	 *  - 자료구조 : 방대한 데이터 보다 효율적으로 관리(조회, 정렬, 추가, 수정, 삭제) 할 수 있도록 도와주는 개념
	 *  - 프레임워크 : 이미 만들어져있는 틀 (뼈대)  => 그냥 가져다 쓰면 됨
	 * 
	 * 	* 배열의 단점과 컬렉션의 장점
	 * 	> 배열의 단점	
	 *	1. 배열은 우선 크기 지정을 해야됨! 한번 지정된 크기를 변경할 수 없음
	 *		새로운 값을 더 추가하고자 한다면 새로운 크기의 배열을 만들고 기존꺼를 복사하는 코드를 직접 저장
	 *	
	 *	2. 배열 중간 위치에 추가한다거나 삭제하는 경우 값을 매번 땡겨주는 복잡한 알고리즘을 직접 기술
	 *	
	 *  3. 한 공간에 한 타입의 데이터들만 저장 가능함
	 * 	> 컬렉션의 장점
	 * 	1. 크기 지정해줄 필요 없음 만일 지정했다고 하더라도 더 많은 데이터들이 들어오면 알아서 사이즈 늘려줌
	 * 	   크기에 제약이 없음
	 * 
	 * 	2. 중간에 값을 추가한다거나 삭제하는 경우 값을 땡겨주는 작업(알고리즘)을 직접 기술할 필요 없음
	 * 	   단지 메소드 호출 만으로 알아서 내부적으로 진행될꺼임
	 * 
	 * 	3. 한 공간에 여러타입의 데이터를 저장 가능
	 * 
	 * 
	 * 		*  방대한 데이터들을 단지 보관만 해두고 조회만 할 경우 배열을 많이 사용
	 * 		   방대한 데이터들을 보관, 추가, 삭제 등등 이런 과정들이 빈번할 경우 컬렉션을 많이 사용
	 * 
	 */
	
	
	
	public static void main(String[] args) {
		
		ArrayList list = new ArrayList(3); // 크기 지정 할수도 있고 안할수도 있음 안하면 기본크기 10
		
		System.out.println(list); // [] : 안에 아무것도 없음! (비어있는 상태)
	
		// E - > ELement : 리스트에 담길 데이터들 (요소)
	
		// 1. add(E e) : 리스트 공간 끝에 전달될 데이터를 추가시켜주는 메소드
		list.add(new Music("24kMagic", "Bruno Mars"));
		list.add(new Music("고라니율", "고라니율"));
		list.add(new Music("TerranTheme", "Blizzard"));
		list.add(new Music("ProtossTheme", "Blizzard"));
		list.add("가보자고");
		
		// 지정된 크기보다 더 많이 넣어도 오류 안남     => 장점1 : 크기에 제약 없음
		// 다양한 타입의 데이터 담을 수 있음			 => 장점3 : 여러타입 보관 가능
		
		System.out.println(list); // list 특징 : 순서유지 하면서 담김(0번 인덱스 차곡차곡)

		// 2. add(int index, E e) : 직접 인덱스를 지정해서 해당 인덱스 위치에 데이터를 추가시켜주는 메소드
		list.add(1, new Music("Brood War Aria", "Blizzard theme"));
		System.out.println(list);
		
		// 중간 위치에 데이터 추가시 복잡한 알고리즘 직접 구현 안함 => 장점2
		
		// 3. remove(int index) : 해당 인덱스 위치의 데이터 삭제시켜주는 메소드
		list.remove(1);
		System.out.println(list);
		
		// 4. set(int index, E e) : 해당 인덱스 위치의 데이터를 새로이 전달된 e로 수정시켜주는 메소드
		list.set(0, new Music("nextLevel", "에스파"));
		System.out.println(list);
		
		// 5. size() : 해당 리스트의 사이즈를 반환시켜주는 메소드 (** 즉즉, 몇개의 데이터가 담겨있는지)
		System.out.println("리스트의 사이즈 : " + list.size());
	
		// 6. get(int index) : 해당 인덱스 위치의 객체를 반환해주는 메소드
		Music m = (Music)list.get(0);
		System.out.println(m);
		// String s = (String)list.get(0);
		// System.out.println(s);
		System.out.println(list.get(1));
		System.out.println(((Music)list.get(1)).getTitle()); // Object 타입이기 때문에 강제 형변환 해줘야한다
		
		// 7. subList(int index1, int index2) : List => 추출해서 새로운 List 반환 : sustring 같은것
		List sub = list.subList(0, 2);
		System.out.println(sub);
		
		// 8. AddAll(Collection c) : 컬렉션을 통쨰로 뒤에 추가시켜주는 메소드
		list.addAll(sub);
		System.out.println(list);
	
		// 9. is Empty() : boolean => 컬렉션이 비어있는지 묻는 메소드
	
		System.out.println(list.isEmpty());
		// 10. clear() : 리스트안에 내용을 싹다 비워주는 메소드
		
		/*
		list.clear();
		
		System.out.println(list);
		System.out.println(list.isEmpty());
		
		*/
		
		// 반복문을 통해 순차적으로 출력
		System.out.println("===================");
		// 1) for loop문
		for(int i=0; i<list.size(); i++) {
			System.out.println(list.get(i));
		}
		System.out.println("===================");
		
		// 2) 향상된 for문
		for(Object o : list) { // o= list.get(0) => o = list.get(1)
			System.out.println(o);
		}
	}
}