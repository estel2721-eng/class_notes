package com.forex;

/*
 * for
 * - 특정한 명령들을 정해진 규칙에 따라 반복처리 할 때 사용하는 제어문임
 * - 반복 횟수를 알고 있을 때 사용하기 적합하다,
 * 
 * 형식
 * 	for(초기값; 조건식; 증감값){
 * 		반복 수행할 문장;
 * 	}
 * 초기값 : 가장 먼저 한번만 수행한다.
 * 조건식 : 초기값 다음으로 수행되고 반복(루프loop)이 될 때마다
 * 		  한번씩 비교하여 반복할지, 안할지를 판단한다.
 * 증감값: 반복이 수행 할 때마다 조건식을 비교하기 전에 항상 수행된다.
 * 		  변수값을 증가 또는 감소시켜 반복을 원활하게 수행시킴
 */
public class ForEx01 {

	public static void main(String[] args) {
		// 1 ~ 5 까지 세로로 한번 가로로 한번 출력하는 프로그램
		int i;
		for (i = 0; i <= 5; i++) {
			System.out.println(i);
		}
		
		System.out.println();
		
		for (i = 1; i <= 5; i++) {
			System.out.println(i+"\t");
		}

	}

}
