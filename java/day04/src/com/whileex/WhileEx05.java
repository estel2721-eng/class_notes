package com.whileex;

/*
 * 프로그램을 실행하다가 종료할지 아니면 계속할지 물어보는 프로그램
 */
import java.io.*;

public class WhileEx05 {
	public static void main(String[] args) throws IOException {
		System.out.println("계속 진행할까? (Y/N)");
		char op = (char) System.in.read();

		System.in.read();
		System.in.read();

		if (op == 'n' || op == 'N') {
			System.out.println("프로그램을 종료합니다.");
			System.exit(0);
//			break;
//			return;
		} // end while

	} // end main
} // end class
