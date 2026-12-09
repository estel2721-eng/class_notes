package com.forex;

/*
 * 사용자로부터 정수를 입력받아 그 수만큼 
 * 3의 배수를 출력하는 프로그램을 구현하시오.
 * 
 * 5를 입력받으면 3 6 9 12 15를 출력하면 됨
 */
import java.util.*;

public class ForEx09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 입력 : ");
		
		int n = sc.nextInt();
		int answer = 1;
		
		for(int i=1; i<=n;i++) {
			answer = i * 3;
			System.out.print(answer + " ");
		}
		
	}
}
