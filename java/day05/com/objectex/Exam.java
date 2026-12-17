package com.objectex;

// 얘는 그냥 설계도임
class Aaaa {
	int a;

	int add(int a, int b) { // 'int'가 반환형
		return a + b; // 정수를 돌려줌
	};

	String getGreeting() { // 'String'이 반환형
		return "안녕하세요"; // 문자열을 돌려줌
	}

	// 돌려받은 값을 변수에 저장 가능
	int result = add(3, 5); // result 에는 8이 들어감

	void printSum(int a, int b) { // 'void'가 반환형 (돌려주는 값이 없음)
		System.out.println(a + b); // 화면에 출력만 하고 끝
	};

}

public class Exam {
	public static void main(String[] args) {
		Aaaa obj = new Aaaa(); // Aaaa 객체 생성

		// 반환형이 있는 메서드 호출 -> 변수에 저장 가능
		int result = obj.add(3, 5);
		System.out.println("result 값: " + result);

		// 반환형이 있는 메서드 호출 -> 변수에 저장 가능
		String msg = obj.getGreeting();
		System.out.println("String 출력 : " + msg);

		// 반환형이 없는(void) 메서드 호출 -> 실행만 시킴
		obj.printSum(3, 5);
	}

}
