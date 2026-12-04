package com.operEx;

/*
 * shift 연산자
 * >> : 오른쪽으로 이동, 정보의 손실이 있다. (나누기)
 * << : 왼쪽으로 이동, 정보를 배로 저장할 수 있다. (곱하기)
 */
public class ShiftOperEx01 {

	public static void main(String[] args) {
		int n = 128;
		System.out.println("n << 3: " + (n << 3));
		System.out.println("n * 8: " + (n * 8));
		System.out.println("- - - - - - -");
		System.out.println("n >> 3: " + (n >> 3));
		System.out.println("n / 8: " + (n / 8));
	}

}
