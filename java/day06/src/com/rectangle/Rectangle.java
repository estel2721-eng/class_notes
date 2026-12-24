package com.rectangle;

/*   [문제]
 *   다음 멤버를 가지고 직사각형을 표현하는 Rectangle 클래스를 작성하시오.
 *   1. int 타입의 x, y, width, height 필드 : 사각형의 점과 크기
 *   2. x, y, width, height 값을 매개변수로 받아 필드를 초기화하는 생성자
 *   3. int square() : 사각형의 넓이를 반환하는 메소드
 *   4. void show() : 사각형의 좌표와 넓이를 출력하는 메소드
 *   5. boolean contains(Rectangle r) : 매개변수로 받은 r이 현재 사각형 안에 있으면 true를 리턴하는 메소드
 *   
 */
public class Rectangle {
	
	private int x;
	private int y;
	private int width;
	private int height;
	
	public Rectangle() {};
	
	public Rectangle(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}
	
	public int square() {
		return width * height;
	}
	
	public void show() {
		// (2, 2)에서 크기가 8x7인 사각형 s의 면적은 56 t는 r을 포함합니다.

        System.out.println("(" +x+ ", " +y+ ")에서 크기가 " +width+ "x" +height+ "인 사각형 s의 면적은 " +square());
    }
	
	public boolean contains(Rectangle r) {
		if(x < r.x && y < r.y && x+width > r.x+r.width && y+height > r.y+r.height) {
			return true;
		} else return false;
			
	}

}
