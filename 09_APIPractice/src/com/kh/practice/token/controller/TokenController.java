package com.kh.practice.token.controller;

import java.util.StringTokenizer;

public class TokenController {
	
	public TokenController() {}
	
	public String afterToken(String str) {
		StringTokenizer stn = new StringTokenizer(str, " ");
		String afterStr = "";
		while(stn.hasMoreTokens()) {
			afterStr += stn.nextToken();
		}
		return afterStr;
	}
	
	public String firstCap(String input) {
		//return input.substring(0, 1).toUpperCase().concat(input.substring(1));
		return input.toUpperCase().charAt(0) + input.substring(1);
	}
	
	public int findChar(String input, char one) {
		int count = 0;
		for(int i=0; i<input.length(); i++) {
			if(one == input.charAt(i)) {
				count ++;
			}
		}
		return count;
	}
}