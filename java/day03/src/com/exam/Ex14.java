package com.exam;

/* 문]


년도와 월과 일을 입력받은 월의 마지막 날짜를 출력하는 프로그램을 구현하시오.
단, 날짜의 범위를 벗어났을 경우 입력 오류를 출력
*/
import java.util.*;

public class Ex14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
// 년, 월을 입력받는다
		int y, m, d;

		System.out.print("년도 입력 :");
		y = sc.nextInt();

		System.out.print("월 입력 :");
		m = sc.nextInt();

		switch (m) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			d = 31;
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			d = 30;
			break;
		case 2:
			if (y % 4 == 0 && y != 100 || y % 400 == 0) {
				d = 29;
			} else {
				d = 28;
			}
			break;
		default:
			d = 0;
			break;
		}
		if (d != 0)
			System.out.println(y + "년 " + m + "월은 " + d + "까지 입니다.");
		else
			System.out.println("입력 오류");
	}

}