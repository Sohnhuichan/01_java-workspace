package com.hw2.model.run;

import com.hw2.model.vo.Circle;
import com.hw2.model.vo.Rectangle;

public class Run {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 크기가 2인 Circle, renctangle 각각 객체 배열 담당
		
		Circle[] cr = new Circle[2];
		Rectangle[] rt = new Rectangle[2];

		// 위의 사용 데이터를 참고하여 각각 초기화

		cr[0] = new Circle(1, 2, 3);
		cr[1] = new Circle(3, 2, 4);

		rt[0] = new Rectangle(-1, -2, 5, 2);
		rt[1] = new Rectangle(-2, 5, 2, 8);
		// 각 도형의 draw 메소드 실행
		
		for (int i = 0; i < cr.length; i++) {
			cr[i].draw();
		}
		for (int i = 0; i < rt.length; i++) {
			rt[i].draw();
		}
	}
}