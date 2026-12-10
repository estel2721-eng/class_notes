package com.nestedfor;

/*
 * break 
 * 1. 반복문(for, while, do ~ while), switch case 문에서 활용됨
 * 2. 강제적으로 해당 반복문을 빠져 나갈 때 쓰이는 제어문
 * 3. break 문을 만날 때 가장 가까운 반복문 한 개를 탈출함
 * 
 * 정수값 20이 되면 탈출
 * 
 */
public class Ex07 {

	public static void main(String[] args) {
		int i = 0;

		while (i <= 100) {
			System.out.print(" " + i);
			if (i == 20)
				break;
			i++;
		}
	}

}
