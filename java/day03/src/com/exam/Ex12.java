package com.exam;

/*	 문]
원의 중심을 나타내는 한 점과 반지름을 실수값으로 입력받는다.
그리고 실수값으로 다른 (x,y)를 입력받아 이 점이 원의 내부에 있는지를 판별하는 프로그램을 구현하시오.
※ 중심에서 점 (x,y) 사이의 거리가 반지름보다 작거나 같으면
	원의 내부에 있다.
	변수 x에 대한 제곱근의 값은 Math.sqrt(x)를 이용하면 됨
	거리 : (원의 중심 - x) * (원의 중심 - x) + (원의 중심 - y)*(원의 중심 - y)
Math.sqrt((원의 중심 - x) * (원의 중심 - x) + (원의 중심 - y)*(원의 중심 - y))
결과
원의 중심과 반지름 입력 : 10 10 6.5
점 입력 : 13 13 
점 (13.0, 13.0)은 원이 안에 있습니다.
*/
import java.util.*;

public class Ex12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double x, y, radius, x2, y2, distance;

		System.out.print("원의 중심과 반지름 입력 : ");
		x = sc.nextDouble();
		y = sc.nextDouble();
		radius = sc.nextDouble();
		System.out.print("점 입력 : ");
		x2 = sc.nextDouble();
		y2 = sc.nextDouble();

// 거리
		distance = Math.sqrt((x - x2) * (x - x2) + (y - y2) * (y - y2));

// 거리가 반지름보다 작으면 원 내부에 존재
// 크면 원 밖에 존재
		if (distance < radius) {
			System.out.println("점 (" + x2 + ", " + y2 + ")는 원 안에 있다.");
		} else {
			System.out.println("점 (" + x2 + ", " + y2 + ")는 원 밖에 있다.");
		}

	}

}