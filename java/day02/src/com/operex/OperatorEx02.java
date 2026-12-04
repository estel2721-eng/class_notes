package com.operex;

//산술연산자 : +, -, *, /, %
public class OperatorEx02 {
	public static void main(String[] args) {
		int a = 10;
		int b = 4;
		
		System.out.printf("%d + %d = %d\n", a, b, a+b);
		System.out.printf("%d - %d = %d\n", a, b, a-b);
		System.out.printf("%d * %d = %d\n", a, b, a*b);

		// b 가 int 이므로 형변환에러가 나게 된다
		// System.out.printf("%d / %f = %f\n", a, b, a/b);
		// b 에 형변환을 해주면 에러가 나지 않는다.
		System.out.printf("%d / %f = %f\n", a, (float)b, a/(float)b); 		
		System.out.printf("%d %% %d = %d\n", a, b, a%b);
	}
}
