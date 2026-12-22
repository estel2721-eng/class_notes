package com.objectex;

import java.io.*;

public class MethodEx02 {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	// 최대값을 구하는 기능
	public static int aaa() throws IOException {
		System.out.print("첫번째 수 : ");
		int x = Integer.parseInt(br.readLine());

		System.out.print("두번째 수 : ");
		int y = Integer.parseInt(br.readLine());

		if (x > y) {
			return x;
		} else {
			return y;
		}
	}

	// 두 정수 사이의 합계
	public static void bbb() throws IOException {

		System.out.print("첫번째 수 : ");
		int a = Integer.parseInt(br.readLine());

		System.out.print("두번째 수 : ");
		int b = Integer.parseInt(br.readLine());

		int sum = 0;

		if (a > b) {
			int temp;
			temp = a;
			a = b;
			b = temp;
		}

		for (int i = a; i <= b; i++) {
			sum += i;
		}
		System.out.println("a부터 b까지의 합계 : " + sum);
	}

	// 숫자가 큰 순서대로 출력하는 기능
	public static String ccc(int x, int y, int z) throws IOException {
		if (y >= x && y >= z) {
			int temp;
			temp = x;
			x = y;
			y = temp;
		} else if (z >= x && z >= y) {
			int temp;
			temp = x;
			x = z;
			z = temp;
		}
		if (z >= y) {
			int temp = y;
			y = z;
			z = temp;
		}

		String str = x + ">=" + y + ">=" + z;

		return str;
	}

	public static void main(String[] args) throws IOException {
		int n = 0;

		while (true) {
			System.out.print("1:최대값 2:사이의 합 3:수열 4:종료 =>");
			n = Integer.parseInt(br.readLine());

			if (n == 1) {
				int a = aaa();
				System.out.println("두 정수 중 큰 수는 : " + a);
			} else if (n == 2) {
				bbb();
			} else if (n == 3) {
				System.out.print("첫번째 수 : ");
				int a = Integer.parseInt(br.readLine());
				System.out.print("두번째 수 : ");
				int b = Integer.parseInt(br.readLine());
				System.out.println("세번째 수 : ");
				int c = Integer.parseInt(br.readLine());

				String str = ccc(a, b, c);
				System.out.println("값이 큰 순서대로 출력 : " + str);

			} else if (n == 4) {
				System.out.println("프로그램을 종료합니다.");
				break;
			} else {
				System.out.println("메뉴를 잘못 선택하셨습니다.");
			}
		}

	}

}
