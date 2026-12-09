package com.whileex;

/*
 * while 문
 * - for 문과 유사함, 특정 명령들을 반복적으로 처리
 * - for 문은 반복 횟수를 정확히 알고 있는 경우 많이 사용하지만,
 * - while 문은 반복횟수를 정확히 알지 못할 경우 사용함
 * 
 * 무한 루프에 빠지기 쉽다
 * 
 * 형식 
 * 
 * 초기값; 
 * while(조건식){
 * 	반복 수행할 문장;
 * 	증감값;
 * }
 */
public class WhileEx01 {
	public static void main(String[] args) {
		int i = 1, sum = 0;

		while (i <= 100) {
			sum += i;
			i++;
		}
		System.out.println("1 ~ 100점 까지의 합계 : " + sum);

	}
}
