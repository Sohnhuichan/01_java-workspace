package com.kh.chap01_list_basic.run;

import java.util.ArrayList;
import java.util.List;

import com.kh.chap01_list_basic.model.vo.Music;

public class GenericListRun {
	public static void main(String[] args) {
		
		// <Music> 으로 제네릭 설정함
		
		// 별도로 제네릭 설정을 하지 않으면 <Object> 자동설정
		ArrayList/*Object*/<Music> list = new ArrayList/*Object*/<Music>();
	
		list.add(new Music("Attention", "NewJeans"));
		list.add(new Music("BroodWarAria", "Blizzard entertainment"));
		// list.add("가보자고"); 다른 타입 담기 불가
		
		list.add(1, new Music("진심이 담긴 노래", "케이시"));
		// list.add(2, "가보자고");
		System.out.println(list);
		
		List<Music> sub = list.subList(0, 2);
		
		list.addAll(sub);
		
		System.out.println(list);
		
		Music m = list.get(0);
		System.out.println(m);
		
		System.out.println(list.get(0).getTitle());

		for(Music o : list) { // o=list.get(0) => o=list.get(1)
			System.out.println(o);
		}
	}
	
	/*
	 * <제네릭>을 사용하는 이유
	 * 1. 명시된 타입의 객체만 저장하도록 제한을 둘 수 있음
	 * 2. 컬렉션 저장된 객체를 꺼내서 사용할 떄 매번 형변환 하는 절차를 없애기 위해
	 */
	
	
}