package com.switchex;

import java.util.*;

public class SwitchEx07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("무슨 커피를 드릴까요? : ");

		String order = sc.next();

		int price = 0;
		switch (order) {
		case "에스프레소":
			price = 1500;
			break;

		case "아메리카노":
			price = 2000;
			break;

		case "카페라떼":
		case "카페모카":
		case "카푸치노":
			price = 3000;
			break;
		}
		
		System.out.println(order +"는 " + price + "원 입니다.");
	}

}
