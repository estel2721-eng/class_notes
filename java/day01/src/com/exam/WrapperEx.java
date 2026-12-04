package com.exam;

// Wrapper Class : 기본 자료형의 클래스화 시킴 (객체화시킴)
/*
 * 기본 자료형 -> 클래스화
 * boolean	-> Boolean
 * byte 	-> Byte
 * short	-> Short
 * int		-> Integer
 * long		-> Long
 * float	-> Float
 * double	-> Double
 * char		-> Character
 * 
 */
public class WrapperEx {

	public static void main(String[] args) {
		byte a_min = Byte.MIN_VALUE;
		byte a_max = Byte.MAX_VALUE;

		char b_min = Character.MIN_VALUE;
		char b_max = Character.MAX_VALUE;

		int c_min = Integer.MIN_VALUE;
		int c_max = Integer.MAX_VALUE;

		float d_min = Float.MIN_VALUE;
		float d_max = Float.MAX_VALUE;

		System.out.println("byte = " + a_min + "~" + a_max);
		System.out.println("char = " + (int)b_min + "~" + (int)a_max);
		System.out.println("int = " + c_min + "~" + c_max);
		System.out.println("float = " + (int)d_min + "~" + (int)d_max);
	}

}
