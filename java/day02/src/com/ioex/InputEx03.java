package com.ioex;

/* 
 * 숫자 하나 입력 받기
 * int n = System.in.read()- 48;
 * int n = System.in.read()- '0';
 * 
 */
import java.io.*;

public class InputEx03 {
	public static void main(String[] args) throws IOException {
//		try {
//			System.out.print("숫자 입력 : ");
//			int n = System.in.read() - 48;
//			System.out.println(n);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}

		System.out.print("첫번째 수 입력 : ");
		int n1 = System.in.read() - 48;

		/*
		 * System.in.read(); // '\r' 을 입력받아서 처리하는 부분 System.in.read(); // '\n' 을 받아서
		 * 처리하는 부분
		 */

		System.in.skip(2);

		System.out.print("두번째 수 입력 : ");
		int n2 = System.in.read() - 48;

		System.out.println("숫자 " + (n1 > n2 ? n1 : n2) + "가 더 크네요");

		System.out.println(n1);
		System.out.println(n2);
	}
}
