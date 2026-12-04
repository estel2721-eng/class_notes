package com.exam;


/* 문]


		정수 세개를 입력받고 세개의 정수 중 중간 크기의 수를 구하는 프로그램을 구현하시오.
		주의 : 평균값을 구하는 것이 아님 ~~ 
		결과 
		정수 세개 입력 : 20 100 33
		중간 값 : 33
		
		첫번째 정수 : 20
		두번째 정수 : 100
		세번째 정수 : 33
		중간값 : 33
 */
import java.util.*;
public class Ex08 {


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a, b, c, median = 0;
		System.out.print("정수 세개 입력 : ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		// 첫번째 입력받은 정수를 중간값으로 초기화한다.
		median = a;
		
		// 초기화된 중앙 값을 두번째 정수와 비교하고 다시 세번째 정수와 비교
		// 첫번째 값이 중앙값이 될 수 있는 조건
		if((a >=b && a <= c) || (a >= c && a <= b)) {
			median =a;
		}else if((b >=a && b <= c) || (b >= c && b <= a)) {
			//두번째 정수값이 중앙값이 될 수 있는 조건
			median =b;
		}else {// 위 두 조건을 만족하지 않을 경우
			// 세번째 정수가 중앙값이 됨
			median = c;
		}
		System.out.println("중앙 값 :"+median);
	}	
}


