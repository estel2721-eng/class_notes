package com.operex;

public class OperatorEx09 {
	public static void main(String[] args) {
		String str1 = "abc";
		String str2 = new String("abc");
		// String 클래스의 객체를 생성함 (new 연산자를 사용)
		
		System.out.printf("\"abc\"==\"abc\" => %b%n", "abc" == "abc");
		System.out.printf("str1==\"abc\" => %b%n", str1 == "abc");
		
		System.out.printf("str2==\"abc\" => %b%n", str2 == "abc");
		// str2 와 abc 의 내용이 같은데 == 로 비교하면 false 로 처리된다.
		// 내용은 같지만 서로 다른 객체이므로 다르게 처리된다.

		System.out.printf("str1==equals(\"abc\") => %b%n", str1.equals("abc"));
		System.out.printf("str2==equals(\"abc\") => %b%n", str2.equals("abc"));
		System.out.printf("str2==equalsIgnoreCase(\"ABC\") => %b%n", str2.equals("abc"));
		// 문자열을 비교할 때는 항상 equlas() 메소드를 사용해야 한다.
		// 만일 대소문자를 구별하지 않고 비교하고 싶다면 
		// equals() 대신 equalsIgnoreCase 메소드를 사용하면 됨
	}
}
