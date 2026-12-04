package com.ioex;
/*
 * ASCII (American Standard Code for Information)
 *  - 미국 정보 교환 표준 부호 
 *  
 *  int i = System.in.read();
 *  기본적인 아스키 코드 값
 *  48 - 57, 65 - 90, 97 - 122
 *  
 *  \r => 13
 *  
 *   System.in.read()
 *   - 표준 입력 스트림에서 1바이트씩 읽는 메소드
 * 	 - 반환 자료형은 int
 * 	 - 반환 범위는 0~255
 * 	 - 입력의 끝(EOF)이면 -1 반환
 * 	 - ASCII 문자를 입력하면 해당 ASCII 코드값 반환
 * 	 - 숫자 문자를 정수로 변환하려면 '0'(48)을 빼면 됨
 * 	 - IOException 예외 처리가 필요함
 * 
 */
import java.io.*;
public class InputEx01 {
	public static void main(String[] args) throws IOException{
		System.out.printf("문자 입력 : ");
		int i = System.in.read();
		System.out.println("ASCII 코드 값: " + i);
		
//		char a = (char)System.in.read();
//		System.out.println("ASCII 코드 값: " + a);
	}
}
