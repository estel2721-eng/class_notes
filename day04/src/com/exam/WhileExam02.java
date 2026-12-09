package com.exam;

// 10 부터 0까지 1씩 감소 시켜가면서 출력하는 프로그램
public class WhileExam02 {
	public static void main(String[] args) {
		int i = 10;
		System.out.println("카운트 다운 시작!");

		while (i-- != 0) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException ii) {
				Thread.currentThread().interrupt();
				break;
			}
		}
		System.out.println("GAME OVER");
	}
}
