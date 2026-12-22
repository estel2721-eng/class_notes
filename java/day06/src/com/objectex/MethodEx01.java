package com.objectex;

public class MethodEx01 {

	public static void main(String[] args) {
		MethodEx me = new MethodEx();
		int x = 10;
		int y = 10;
		int a, b, c, d;

		a = me.add(x, y);
		b = me.sub(x, y);
		c = me.multi(x, y);
		d = me.division(x, y);

//		System.out.println("더한 값 : " + me.add(x,y));
		System.out.println("더한 값 : " + a);
		System.out.println("뺀 값 : " + b);
		System.out.println("곱한 값 : " + c);
		System.out.println("나눈 값 : " + d);
	}
}
