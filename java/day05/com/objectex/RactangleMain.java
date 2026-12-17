package com.objectex;

import java.util.*;

public class RactangleMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Rectangle r = new Rectangle();

		int w, h, area;

		// 입력
		System.out.print("가로 : ");
		// r.width = sc.nextInt();
		// w = sc.nextInt();
		r.width = sc.nextInt();

		System.out.print("세로 : ");
		r.height = sc.nextInt();

		// h = sc.nextInt()
		area = sc.nextInt();
		// area = r.getArea(w, h);
//		System.out.println("가로가 " + w +  "세로가" + h + " 인 사각형의 면적은" + area + "입니다.");
		System.out.println("가로가 " + r.width + " 세로가 " + r.height + " 인 사각형의 면적은" + area + "입니다.");

		// 메소드 호출에서 입력받은 가로와 세로의 값을 인자값으로 전달한다.
		
	}

}
