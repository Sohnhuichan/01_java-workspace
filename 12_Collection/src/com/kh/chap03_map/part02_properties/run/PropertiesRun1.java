package com.kh.chap03_map.part02_properties.run;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import com.kh.chap03_map.part01_hashMap.model.vo.Snack;

public class PropertiesRun1 {
	public static void main(String[] args) {
		
		// Properties : Map 계열의 컬렉션 => 키 + 벨류세트로 저장
		// HashMap과의 차이점 : Properties에는 키 값도 String, Value 값도 String 으로 넣어줘야함
		
		Properties prop = new Properties();
		/*
		prop.put("다이제", new Snack("choco flavour", 1500));
		prop.put("새우깡", new Snack("salty flavour", 500));
	
		System.out.println(prop);
		System.out.println(prop.get("다이제"));
		
		// 하지만 Properties 사용하는 경우는 주로 Properties에 담긴 것들을 파일로 출력 또는 입력 받아 올때 사용됌
		// Properties에서 제공하는 store(), load() 메소드를 사용하기 위해서
		
		try {
			prop.store(new FileOutputStream("text.properties.txt"), "properties Test");
		} catch (FileNotFoundException e) {
			// ClassCastException
			// 내부적으로 store 메소드 실행시 Properties에 담겨있는 키 + 벨류 세트를 String으로 담음
			
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		*/
		// 파일 입출력 하고싶으면 다른 메소드를 사용해야함
		
		// 1.  setProperty(String key, String value)
		
		prop.setProperty("List", "ArrayList");
		prop.setProperty("Set", "HashSet");
		prop.setProperty("Map", "HashMap");
		prop.setProperty("Map", "Properties");
	
		System.out.println(prop); // 저장 순서 유지 안됨, key 값 중복시 덮어쒸워짐
	
	
		// 2. getProperty(String key) : String
		System.out.println(prop.getProperty("List"));
		System.out.println(prop.getProperty("ssss")); // 존재하지 않는 키값 입력시 Null 나옴
	
		try {
			// 3. store(Outputstream os, String comment) : Properties에 담겨있는 key - value 값들을 출력해주는 메소드
			prop.store(new FileOutputStream("test.properties.txt"), "properties");
			
			// 4. StoreToXML(OutputStream os, String comment);
			prop.storeToXML(new FileOutputStream("test.xml"), "propertiesTest");
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}
