package com.ioex;

/* 숫자열 (두자리 이상의 숫자 입력 받기)
 * 
 * BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 * String imsi = br.readLine();
 * 
 * 입력받은 문자열을 숫자로 바꿈
 * int i = Integer.parseInt(imsi);
 * 
 * 숫자를 문자로 바꾸려면
 * String ss = String.valueOf(i);
*/
import java.io.*;

public class InputEx05 {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int kor, eng, mat, sum;
		
		System.out.print("국어 점수 : ");
		kor = Integer.parseInt(br.readLine());

		System.out.print("영어 점수 : ");
		eng = Integer.parseInt(br.readLine());

		System.out.print("수학 점수 : ");
		mat = Integer.parseInt(br.readLine());

		sum = kor + eng + mat;
		System.out.println("총점 : " + sum);
		
		float avg = 0.0f;
		avg = sum/3.0f;
		
		System.out.printf("평균 : %.2f\n", avg);
		
	}
}
