package java_study;

/*
 * 
 * 문제
 * 배열과 반복문을 이용하여 프로그램을 구현하시오.
 * 정수로 된 돈의 액수를 입력받아 오만원권, 만원권, 천원권, 500원, 100원
 * 50원 10원 1원이 각각 몇개인지를 반환하는 프로그램을 구현하시오.
 * 
 */

import java.util.*;

public class array07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("금액 입력 : ");
		int n = sc.nextInt();

		int arr[] = { 50000, 10000, 1000, 500, 100, 50, 10, 1 };

		int sum[] = new int[8];

		for (int i = 0; i < arr.length; i++) {

			sum[i] = n / arr[i];
			n = n % arr[i];

			if (sum[i] != 0) {
				System.out.print(arr[i] + "원 " + sum[i] + "개 ");
			} 
		}

	}
}
