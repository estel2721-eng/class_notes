package com.switchex;

// 1. 다양한 처리문을 두고 조건값에 의해 하나의 처리문이나
// 여러개의 처리문을 한번에 수행하는데 유용한 조건문임
// 2. if 문은 조건이 boolean 형 이지만
// switch 문은 정수형과 문자형이 가능함
// long, boolean, float, double은 조건으로 사용 안함
// 4. break 문은 하나의 조건값마다 하나의 수행문만 필요할 경우 사용함
// 단, break 문이 없을 경우 다음 break 문을 만날때까지 모든 수행을 실행함
// 5. 인자값과 비교값 1,2,3이 모두 일치하지 않으면 default 문으로 처리함
// 6. 케이스 문 뒤에 오는 조건 값이 중복되지 않도록 해야함
// 중복되면 오류가 발생됨
// 
//		형식 
//		switch(인자값) {
//		case 조건값1:
//			수행문; break;
//		case 조건값2:
//			수행문; break;
//		case 조건값3:
//			수행문; break;
//		default: -> 일치하는 조건이 단 하나도 없으면 실행
//			수행문;
//		}

import java.util.*;

public class SwitchEx01 {

	public static void main(String[] args) {
		// 월을 입력받아 월에 해당하는 계절을 출력하는 프로그램을 구현하시오

		Scanner sc = new Scanner(System.in);
		System.out.println("월 입력 : ");
		int month;
		month = sc.nextInt();
		String season;

		if (month == 3 || month == 4 || month == 5) {
			System.out.println("봄입니다.");
		} else if (month == 6 || month == 7 || month == 8) {
			System.out.println("여름입니다.");
		} else if (month == 9 || month == 10 || month == 11) {
			System.out.println("가을입니다.");
		} else if (month == 12 || month == 1 || month == 2) {
			System.out.println("겨울입니다.");
		}

		switch (month) {

		case 3:
		case 4:
		case 5:
			System.out.println("봄 입니다");
			break;

		case 6:
		case 7:
		case 8:
			System.out.println("여름 입니다");
			break;

		case 9:
		case 10:
		case 11:
			System.out.println("가을 입니다");
			break;

		case 12:
		case 1:
		case 2:
			System.out.println("겨울 입니다");
			break;

		default:
			System.out.println("계절이 아닙니다.");
		}
	}
}
