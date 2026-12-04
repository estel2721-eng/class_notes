package com.operEx;

import java.util.*;

public class CondiEx01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n ; // 임의의 정수를 입력받아 저장하는 변수
		String str; // 홀수 짝수를 판정한 결과를 저장하는 변수
		// 입력
		System.out.print("정수 입력 : ");
		n = sc.nextInt(); // n = 17
		if(n%2 == 0) {
			System.out.println("짝수");
		}else {			
			System.out.println("홀수");
		}
		// 삼항연산자
		str = n%2 == 0 ? "짝수" : "홀수";
		System.out.println(str);
	}

}
