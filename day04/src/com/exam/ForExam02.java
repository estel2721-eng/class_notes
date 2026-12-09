package com.exam;

/*
 * 양의 실수를 입력받은 합의 평균을 구하는 프로그램을 구현
 * 단, 음의 정수가 입력되면 종료하고 평균을 출력하시오
 * 
 * 결과
 * 양의 실수 입력 : 1.1
 * 양의 실수 입력 : 2.2
 * 양의 실수 입력 : 3.3
 * 양의 실수 입력 : 4.4
 * 양의 실수 입력 : -5.5
 * 지금까지의 평균
 * 
 */
import java.util.Scanner;

public class ForExam02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("실수 입력 : ");
		float n = sc.nextFloat();

		float sum = 0.0f;
		int count = 0;

		for (; n >= 0.0f;) {
			sum += n;
			count++;

			System.out.println("실수 입력 : ");
			n = sc.nextFloat();
		}

		if (count > 0) {
			float result = sum / count;
			System.out.println("평균 : " + result);
		} else {
			System.out.println("입력된 데이터가 없습니다.");
		}

		sc.close();
	}
}