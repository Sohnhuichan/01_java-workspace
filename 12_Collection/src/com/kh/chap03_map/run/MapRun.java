package com.kh.chap03_map.run;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

import com.kh.chap03_map.part01_hashMap.model.vo.Snack;

public class MapRun {

	public static void main(String[] args) {
		
		HashMap hm = new HashMap();
		
		// 계층구조를 보면
		// List s통적으로 add 메소드 이용
		
		// Map 계열은 Collection을 구현한 클래스가 아님
		// => 추가하고자 할 때 put 메소드 이용 ( 이떄 키 + 벨류 세트로 담아야됨 )
		
		// 1. put(K key, V value) : 컬렉션에 키 벨류 세트로 추가시켜주는 메소드
		hm.put("다이제", new Snack("choco flavour", 1500));
		hm.put("칸쵸", new Snack("sweet", 600));
		hm.put("새우깡", new Snack("salty", 500));
	
		hm.put("포테이토칩", new Snack("salty", 500));
		
		System.out.println(hm); // {Key = value, Key = Value}
		// 저장되는 순서 유지가 안됨! value 값이 중복되도 키 값이 중복 안되면 잘 저장됨...!
		hm.put("새우깡", new Snack("spicy", 700));
		// 동일한 키값으로 다시 추가하는 경우 value값으로 덮어 쒸워짐 (중복된 키값 공존할 수 없음! 키값이 식별자 같은 개념)
		
		System.out.println(hm);
		// 2. get(Object key) : V => 컬렉션에서 해당 키값을 가지는 Value 값을 반환시켜주는 메소드
		Snack s = (Snack)hm.get("다이제");
		System.out.println(s);
		
		// 3. size() : 컬렉션에 담겨있는 객체들의 개수 반환
		System.out.println("몇개 있을까? : " +hm.size() + "개 있음");
		
		// 4.replace(K key, V value)  => 컬렉션에서 해당 키 값 찾아서 다시 전달된 value값으로 수정해주는 메소드
		hm.replace("포테이토칩", new Snack("very salty", 1000));
		
		
		System.out.println(hm);
		
		// 5. remove(Object key) => 컬렉션에서 해당 키값 찾아서 그-키 벨류 세트로 삭제시켜주는 메소드
		hm.remove("포테이토칩");
		System.out.println(hm);
		
		System.out.println("========================");
		
		// map 공간에 담긴 모든 키값과 벨류 값 다 출력하고자 할 때
		// for each문 안됨
		
		// ArrayList도 안됨
		// ArrayList list = new ArrayList<hm>();
		
		// Iterator 반복자 이용
		// hm.iterator(); // 곧바로 iterator() 호출 못함, 이유는 iterator()는 List, Set 에서만 쓸 수 있는 메소드
		
		// Map을 Set으로 바꿔주는 메소드 제공함! (게다가 2개나!!)
		// Map => Set
		
		// 1. KeySet() 이용하는 방법
		// 1) hm에 있는 키들만 Set 담기(키들의 집합 형태)
		Set<String> keySet = hm.keySet();
		
		// 2) 1번 과정에서 작업된 keySet을 Iterator에 담기
		Iterator itKey = keySet.iterator();
		
		
		// 3) 반복문을 통해서 뽑기
		while(itKey.hasNext()) {
			String key = (String)itKey.next();
			Snack value = (Snack)hm.get(key);
			System.out.println(key + "=" + value);
		}
		
		System.out.println("=======================");
	
		// 2. entrySet() 이용하는 방법
		// 1) hm.entryset() : Set
		Set <Entry<String, Snack>>/*<Entry<String, Snack>>*/ entrySet = hm.entrySet();
	
		// 2) entrySet. iterator()
		Iterator itEntry = entrySet.iterator();
		
		// 3) 반복문 통해 가져오기
		while(itEntry.hasNext()) {
			Entry<String, Snack> entry = (Entry<String, Snack>) itEntry.next(); // 이 안에 key, value 다 담을수 있음
			
			String key =entry.getKey();
			Snack value = entry.getValue();
			
			System.out.println(key + "=" + value);
		}
	}
}