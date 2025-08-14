package com.kh.run;

public class BubbleSortRun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 22, 90, 30, 68, 87, 1, 13 };
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 1; j < arr.length; j++) { // 앞에 숫자가 뒤에 숫자보다 클 경우
				if (arr[j - 1] > arr[j]) { // 임시보관소에 앞에 있는 숫자(더큰숫자) 보관
					temp = arr[j - 1]; // 더 작은 숫자를 앞자리에 넣기ㅏ
					arr[j - 1] = arr[j]; // 임시보관소에 보관했던 숫자를 뒷자리에 넣기
					arr[j] = temp;
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
