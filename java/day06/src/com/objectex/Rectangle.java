package com.objectex;
/*
 * 사각형의 가로와 세로를 입력받아 
 * 사각형의 면적을 구하는 프로그램을 구현하시오.
 * 가로 : width
 * 세로 : height
 * 
 */

public class Rectangle {
	// 멤버 필드
	int width;
	int height;

	public int getArea(int width, int h) {
		this.width = width;
		height = h;
		return width * height;
	}

}
