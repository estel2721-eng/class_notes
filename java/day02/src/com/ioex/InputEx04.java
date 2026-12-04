package com.ioex;

/*
 * 문자열 입력 받기
 * 
 * - 2개로 만듦
 * InputStreamReader is = new InputStreamReader(System.in);
 * BufferedReader br = new BufferedReader(is);
 * 
 * - 한번에 만듦
 * BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 * br.readLine(); -> 버퍼에 있는 내용을 읽어라 (한 줄에 있는 전체 내용)
 * String name = br.readLine()
 * 
*/
import java.io.*;

public class InputEx04 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.print("이름 입력 : ");
		String name = br.readLine();

		System.out.print("주민번호 입력: ");
		String jumin = br.readLine();

		System.out.print("주소 입력: ");
		String address = br.readLine();
		
		System.out.println();
		
		System.out.println("이름 : " + name);
		System.out.println("주민번호 : " + jumin);
		System.out.println("주소 : " + address);
	}
}
