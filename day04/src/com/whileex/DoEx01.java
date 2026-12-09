package com.whileex;
/*
 * 사용자로부터 정수를 계속 입력받아 더한다
 * 만약 0이 입력되면 지금까지 입력한 정수를 출력하고
 * 종료하는 프로그램을 구현하시오
 * do ~ while 문을 활용
 * 
 */

import java.util.*;

public class DoEx01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = 0, sum = 0;

		do {
			System.out.println("정수 입력 (0 종료) : ");
			n = sc.nextInt();
			sum += n;
			n++;
		} while (n != 0);
		
		System.out.println("지금까지 입력한 정수의 합");
	}

}
