package com.exam;

// 실수형 : float, double -> 실수형의 기본은 double
// 		   float  자료형은 마지막에 f 문자로 표기함
public class FloatEx {

	public static void main(String[] args) {
		float var1, var2;
		var1 = 3.4f;
		var2 = 55.55f;

		double var3, var4;
		var3 = 3.4;
		var4 = 55.55;

		System.out.println("var1 : " + var1);
		System.out.println("var2 : " + var2);
		System.out.printf("var1 : %f\n", var1);
		System.out.printf("var2 : %f\n", var2);
		System.out.printf("var3 : " + var3 +"\n");
		System.out.printf("var4 : " + var4 + "\n");
	}

}
