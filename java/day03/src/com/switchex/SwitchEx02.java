package com.switchex;

/*
 * 가위바위보 승패 판단 원리
 *
 * 가위 : 1
 * 바위 : 2
 * 보   : 3
 *
 * 사람의 숫자 - 컴퓨터의 숫자
 *
 * 결과가 0이면 무승부
 * 결과가 -1 또는 2이면 컴퓨터 승리
 * 결과가 1 또는 -2이면 사람 승리
 *
 * 9가지 경우의 수를 뺄셈을 이용하여
 * 3가지 조건으로 간단하게 표현할 수 있음.
 * 
 * 
 * 1. 사용자 가위1,바위2,보3를 키보드로 입력받음
 * 2. 컴퓨터는 123 중 하나의 숫자를 임의로 생성하여 선택
 * 	  랜덤으로 값을 추출 할 때는 Math.random()메소드를 활용
 * 	  random() 메소드를 활용하여 값을 추출하면
 *    값의 범위는 0.0 ~ 1.0 까지의 실수(double)값을 반환함
 *    
 *    만약 1과 3 사이의 정수를 추출한다면
 *    1. 각 변에 3을 곱한다 (0,1,2)
 *    		0.0 *3 <= Math.random()*3< 1.0*3
 *    		-> 0.0 <= Math.random()*3< 3.0
 *       		
 *    2. 각 변을 int 형으로 변환한다.
			(int)0.0 *3 <= (int)(Math.random()*3) < (int)1.0*3
			
 *    3. 각 변에 1을 더함
 *    		(int)0.0 *3 + 1 <= (int)(Math.random()*3) + 1 < (int)1.0*3 +1
 *    
 */

import java.util.*;

public class SwitchEx02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("가위(1) 바위(2) 보(3) 를 숫자로 입력해주세요 : ");
		int computer = (int) (Math.random() * 3) + 1;
		int human;
		human = sc.nextInt();

		String humanStr = "";
		String computerStr = "";

		switch (human) {
		case 1:
			humanStr = "가위";
			break;
		case 2:
			humanStr = "바위";
			break;
		case 3:
			humanStr = "보";
			break;
		}

		switch (computer) {
		case 1:
			computerStr = "가위";
			break;
		case 2:
			computerStr = "바위";
			break;
		case 3:
			computerStr = "보";
			break;
		}

		int result = human - computer;

		if (human <= 0 || human >= 4) {
			System.out.println("1 ~ 3 사이의 숫자가 아닙니다.");
		} else {
			System.out.println("당신 : " + humanStr);
			System.out.println("컴퓨터 : " + computerStr);
			switch (result) {
			case -1:
			case 2:
				System.out.println("패배!");
				break;
			case 1:
			case -2:
				System.out.println("승리!");
				break;
			default:
				System.out.println("무승부입니다.");
			}
		}

//		if (human <= 0 || human >= 4) {
//			System.out.println("1 ~ 3 사이의 숫자가 아닙니다.");
//		} else {
//			System.out.println("당신 : " + humanStr);
//			System.out.println("컴퓨터 : " + computerStr);
//			if (result == 0) {
//				System.out.println("무승부입니다.");
//			} else if (result == -1 || result == 2) {
//				System.out.println("패배!");
//			} else {
//				System.out.println("승리!");
//			}
//		}
	}

}
