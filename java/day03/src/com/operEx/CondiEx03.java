package com.operEx;

/*
 * 문제)
 * 사용자로부터 임의의 년도를 입력받아 입력받은 년도가
 * 윤년인지, 평년인지를 판별하는 프로그램을 구현하시오.
 * 
 * 윤년 판별 조건
 * - 연도가 4의 배수이면서 100의 배수가 아니거나
 * - 400의 배수이면 윤년이고 그렇지 않으면 평년임
 * 
*/
import java.util.*;

public class CondiEx03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.print("정수 입력 : ");
		n = sc.nextInt();
		String year;
		year = (n % 4 == 0 && n % 100 != 0) || n % 400 == 00 ? "윤년" : "평년";
		System.out.println(year);
	}
}
