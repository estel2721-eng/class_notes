package com.exam;
/*
 * 
 * 정수 10개를 저장하는 배열을 만들고 1에서 10까지 
 * 범위의 정수를 랜덤으로 생성하여 배열을 저장한 뒤, 
 * 배열에 저장된 정수값의 평균을 출력하는 프로그램을 구현하시오.
 * 
 * 1~10 까지의 정수를 랜덤으로 추출하는 방법
 * (Math.random()*10 +1)
 * 
 */

public class ArrayExam02 {

	public static void main(String[] args) {

		int[] arr = new int[10];
		int sum = 0;
		float avg = 0.0f;

		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 10 + 1);
			sum += arr[i];
			System.out.print(arr[i] + "\t");
		}

		// 평균 계산
		avg = (float) sum / arr.length;

		System.out.println();
		System.out.println("합계 : " + sum);
		System.out.println("평균 : " + avg);

	}

}
