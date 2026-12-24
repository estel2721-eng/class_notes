package com.exam;
/*
 * Grade 클래스를 작성하시오.
 * 세과목을 점수로 입력받아 Grade 객체를 생성하고
 * 점수를 활용하여 평균을 출력한다.
 * 
 * 아래의 main() 메소드를 참고하여 결과가 출력되도록 작성하시오
 * 
 * 결과
 * 국어 : 90
 * 영어 : 88
 * 수학 : 76
 */
import java.util.*;

public class GradeMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int kor, eng, mat;
		System.out.print("국어 : ");
		kor = sc.nextInt();
		System.out.print("영어 : ");
		eng = sc.nextInt();
		System.out.print("수학 : ");
		mat = sc.nextInt();

		Grade ge = new Grade(kor, eng, mat);
		System.out.println("평균은 " + ge.average() + "입니다.");
	}
}
