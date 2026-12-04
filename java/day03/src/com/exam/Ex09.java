package com.exam;

/* 문]


삼각형의 변의 길이를 나타내는 정수 세개를 입력받고 이 세개의 수로 삼각형을 만들 수 있는지 판별하는 프로그램을 구현하시오.

삼각형이 될 수 있는 조건
두변의 합이 다른 한변의 값보다 커야됨

결과
정수 세개 입력 : 4 3 5
삼각형이 됨 ~~
*/
import java.util.*;

public class Ex09 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.print("정수 세개 입력 : ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();

		// 두변의 합이 다른 한변보다 작은 경우 삼각형을 만들 수 없다.
		if ((a + b) < c || (a + c) < b || (b + c) < a) {
			System.out.println("삼각형이 안됨 ~~");
		} else {
			// 그렇지 않으면 삼각형을 만들 수 있다.
			System.out.println("삼각형이 됨");
		}
	}
}