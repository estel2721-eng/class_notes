package com.ioex;

/* 문제
 * 스캐너 클래스로 이름, 도시, 나이, 체중, 독신 여부를 입력받고
 * 출력하는 프로그램을 구현하시오.
 * 단, 입력은 Scanner 클래스를 적용하시오.
 * 
 */
import java.util.*;

public class Exam01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// 변수 선언 : 이름 도시 나이 체중 독신 여부

		String name, city;
		int age;
		double weight;
		boolean isSingle;
		System.out.print("이름 : ");
		name = sc.next();
		System.out.print("나이 : ");
		age = sc.nextInt();
		System.out.print("체중 : ");
		weight = sc.nextDouble();
		System.out.print("독신 여부");
		isSingle = sc.nextBoolean();
		
		// 결과 출력
		System.out.println("이름은 " + name + "이고, 나이는 "
		+age+"이고, 체중은 " +weight+ "이고, 독신여부는" 
		+ isSingle + "입니다.");
		
	}

}
