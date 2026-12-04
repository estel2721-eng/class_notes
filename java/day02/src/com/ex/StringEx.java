package com.ex;

public class StringEx {
	public static void main(String[] args) {
		String name = "Ja" + "Va";
		String str = name + 8.0;

		System.out.println(name);
		System.out.println(str);
		System.out.println(7 + " ");
		System.out.println("  " + 7);
		
		int age = 20, year = 2026;
		float f = 3f;
		char ch = 'A'; //싱글쿼터 '' , 더블쿼터 ""
		
		//* 아스테리크, @에이트
		
		System.out.printf("age : %d / year : %d", age, year);
		System.out.printf("f : %.2f%n", f);
		System.out.printf("name : %s%n", name);
		System.out.printf("ch : %c", ch);
		
		int octNum =  010; //8진수 10, 10진수로는 8
		int hexNum =  0x10; //16진수 10, 10진수로는 16
		int binNum =  0b10; //2진수 10, 10진수로는 2
		
		System.out.printf("octNum : %o, %d%n", octNum,octNum); // 8진수, 10진수
		System.out.printf("hexNum : %x, %d%n", hexNum,hexNum); // 16진수, 10진수
		System.out.printf("binNum : %s, %d%n", Integer.toBinaryString(binNum),binNum); // 2진수
		
		/*
		 * 진수 변환 메서드 
		 * Integer.toBinaryString()
		 * Integer.toOctalString()
		 * Integer.toHexString()
		 */		
	}
}
