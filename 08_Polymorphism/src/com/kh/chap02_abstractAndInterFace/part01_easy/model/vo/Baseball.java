package com.kh.chap02_abstractAndInterFace.part01_easy.model.vo;

public class Baseball extends Sports{

	@Override
	public void rule() {
		System.out.println("3번 아웃되면 공수교체");
	}
	
}
