package com.kh.practice.comp.run;

import com.kh.practice.comp.func.UpAndDown;
import com.kh.practice.comp.func.CompExample;
import com.kh.practice.comp.func.RockPaperScissors;

public class Run {
	public static void main(String args[]) {
		
		CompExample ce = new CompExample();
		//ce.practice4();
		
		UpAndDown uad = new UpAndDown();
		//uad.upDown();
		
		RockPaperScissors rps = new RockPaperScissors();
		rps.rps();
	}
}
