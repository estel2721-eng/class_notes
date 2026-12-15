package com.exam;

/*
 * 로또 번호를 생성하는 프로그램을 구현
 */
public class ArrayExam04 {

	public static void main(String[] args) {
		int[] num = new int[45];

		for (int i = 0; i < num.length; i++) {
			num[i] = (int) (Math.random() * 100 + 1);
//			System.out.print(num[i] + " ");
		}

		// 두 개의 값을 바꿀 때 사용할 변수
		int temp = 0;
		// 랜덤으로 생성한 값을 저장할 변수
		int j = 0;

		for (int i = 0; i < 6; i++) {
			j = (int) (Math.random() * 45); // 0~44

			temp = num[i];
			num[i] = num[j];
			num[j] = temp;
		}

		for (int i = 0; i < 6; i++) {
			System.out.printf(num[i] + "\t");
		}

	}

}
