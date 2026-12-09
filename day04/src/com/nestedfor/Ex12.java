package com.nestedfor;

/*
 * 임의의 정수를 입력받고 *을 출력하는 프로그램을 작성하시오
 * 
 * 결과
 * 정수 : 5
 * 
 * *****
 * ****
 * ***
 * **
 * *
 */
import java.util.*;

public class Ex12 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("정수 입력 : ");
		int n = sc.nextInt();

		for (int i = 0; i <= n; i++) {
			for (int j = n; j > i; j--) {
				System.out.print("*");
			}
			System.out.println();

		}
	}

}
