package com.exam;

/*
 * 가변 배열, 레기드 배열, 비정형 배열
 *  - 자바의 배열은 1차원만씩만 관리함
 * 
 * 형식
 * int[][] arr = new int[3][];
 * arr[0] = new int[2];
 * arr[1] = new int[5];
 * arr[2] = new int[3];
 * 
 * int[][] arr = {
 * 	{25,87},
 * 	{10,20,30,40,50},
 * 	{10,20,30},
 * }
 * 
 * 5명의 학생을 
 * 
 */

public class ArrayExam06 {

	public static void main(String[] args) {
		int[][] score = {
				  	{100,100,100,100},
				  	{20,20,20},
				  	{30,30},
				  	{40,40},				  	
				  	{50,50,50}
				  };
		
		System.out.println("번호	국어	영어	수학	사회	총점	평균");
		System.out.println("= = = = = = = = = = = = = = = = = = = = = = = = = =");
		
		for (int i = 0; i < score.length; i++) {
			int sum =0;
			float avg = 0.0f;
			for(int j = 0; j <score[i].length; j++) {
					sum += score[i][j];
					System.out.printf("%d\t", score[i][j]);
			}
			avg = sum / (float)score[i].length;
			System.out.printf("%d\t%.1f", sum, avg);
			System.out.println();
		}

	}

}
