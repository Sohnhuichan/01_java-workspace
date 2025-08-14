package com.kh.chap03_char.run;

import com.kh.chap03_char.model.dao.FileCharDao;

public class FileCharRun {
	
	// 자동완성 주석 해제 => Window > preferences
	// temp 이라고 검색 => Java > codeTemplates
	// => methodBody, catchBody 이거 수정~
	public static void main(String[] args) {

		FileCharDao dao = new FileCharDao();
		// dao.fileSave();
		dao.fileRead();	
	}
}
