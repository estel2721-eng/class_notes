package com.exam;

/*
 * 형변환
 * 
 * 종류				설명							예
 * 
 * 프로모션			더 큰 자료형으로 변환(자동)	Short a,b;
 * (자동형변환		정보의 손실이 없음				a=10, b=10;
 * ->묵시적 형변환)								a = b = 10;
 * 												int c = a + b;
 * ------------------------------------------------------------
 * 
 * 디모션			더 작은 형으로 변환			int c = 0;
 * 
 * (강제 형변환		정보의 손실 가능성 있음		short s = 10;
 * -> 명시적 형변환)								c=(int)(10+3.5f);
 * 
 * boolean 형은 형 변환이 불가함
 * 
 * 묵시적 변환
 * 	- 적은 데이터 형을 큰 데이터형으로 변환할 때 사용함
 * 	- 컴파일러가 자동으로 변환 시킴
 * 
 * 명시적 변환
 * 	- 큰 데이터형을 작은 데이터형으로 변환할 때 사용함
 *  - 캐스터 연산자를 사용함
 *  
 *  
 */
public class CastingEx {

	public static void main(String[] args) {

		short a, b;
		a = b = 10;
		int c = a + b;
		System.out.println(c); // -> 묵시적 변환
		System.out.println("----------");
		c = 0;
		short s = 10;
		c = (int)(s+3.5f);
		System.out.println(c); // 명시적 변환
		
		/*
		 * 숫자를 문자열로 변환
		 * String ss = String.valueOf(number);
		 * 
		 * 문자열을 숫자로 변환
		 * byte b = Byte.parseByte(str);
		 * short s = Short.parseShort(ss);
		 * int i = Integer.parseInt(ss);
		 * long lo = Long.parseLong(ss);
		 * float f = Float.parseFloat(ss);
		 * double d = Double.parseDouble(ss);
		 * 
		 */
		
		int number = 100;
		
		String ss = String.valueOf(number);
		
		ss = "10";
		
		byte bb = Byte.parseByte(ss);
		short sss = Short.parseShort(ss);
		int ii = Integer.parseInt(ss);
		long lo = Long.parseLong(ss);
		float ff = Float.parseFloat(ss);
		double dd = Double.parseDouble(ss);
		
		System.out.println("----------");
		System.out.println(bb);
		System.out.println(sss);
		System.out.println(ii);
		System.out.println(lo);
		System.out.println(ff);
		System.out.println(dd);
	}

}
