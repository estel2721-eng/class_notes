package com.exam;

/* 문]


2차원 평면에서 직사각형은 왼쪽 상단 모서리와 오른쪽 하단 모서리의
두점으로 표시한다. (100, 100)과 (200,200)의 두 점으로 이루어진 직사각형이 있을때 정수 x와 y값을 입력받고
점 (x,y)가 이 직사각형 안에 있는지를 판별하는 프로그램을 구현하시오.

결과
x : 150
y : 150
(150,150)은 사각형 안에 있습니다.
*/
import java.util.*;

public class Ex11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x, y;
		System.out.print(" x : ");
		x = sc.nextInt();
		System.out.print(" y : ");
		y = sc.nextInt();

		if ((x >= 100 && x <= 200) && (y >= 100 && y <= 200)) {
			System.out.println("(" + x + "," + y + ")은 사각형 안에 있습니다.");
		} else {
			System.out.println("(" + x + "," + y + ")은 사각형 안에 없습니다.");
		}
	}

}
