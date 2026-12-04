package com.exam;

/* 문]
369 게임을 구현해보자
1~99까지의 정수를 입력받고 정수 중에 3,6,9 중 하나가 있는 경우
*		"박수짝"을 출력하고, 두 개 있는 경우 "박수짝짝"을 출력하는 프로그램을 구현하시오.
*		만약 키보드로 입력한 수가 13이면 박수짝을, 36이면 박수짝짝을 출력하면 됨
*
*		결과
*		1~99 사이의 정수 입력 : 36
*		박수짝짝
*
*/
import java.util.*;

public class Ex10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;// 입력받은 정수를 저장할 변수
		int cnt = 0; // 369 중 하나라도 존재하면 cnt를 증가함
		int sib; // 십의 자리인지를 검사
		int il; // 일의 자리인지를 검사
		System.out.print("1~99까지의 정수 입력 : ");
		n = sc.nextInt();

		if (n >= 1 && n <= 99) {
			sib = n / 10;
			il = n % 10;
			if (sib != 0 && sib % 3 == 0) {
				cnt++; // 십의 자리 정수 중에 3,6,9 중 하나가 있으면 증가
			}
			if (il != 0 && il % 3 == 0) {
				cnt++; // 일의 자리 정수 중에 3,6,9 중 하나가 있으면 증가
			}
			if (cnt == 2) {
				System.out.println("박수짝짝");
			} else if (cnt == 1) {
				System.out.println("박수짝");
			} else {
				System.out.println("박수없음");
			}
		} else {
			System.out.println("정수의 범위가 벗어났습니다.");
		}

	}
}
