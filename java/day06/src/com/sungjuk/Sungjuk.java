package com.sungjuk;

/*
 * 인원 수를 입력받아, 입력받은 인원수만큼 이름,
 * 각 과목별 점수, 총점, 평균, 석차를 계산하는 클래스
 * 속성(멤버변수) : 인원수, 객체배열(Record 배열)
 * 기능(메서드) : 인원수 입력, 점수 입력, 총점, 평균, 석차 계산, 결과 출력
 */

import java.util.*;

public class Sungjuk {
	// 속성(변수 선언)
	int inwon;
	Record[] re;
	Scanner sc;

	public Sungjuk() {
		sc = new Scanner(System.in);
	}

	// 인원수를 입력 받는 기능
	public void set() {
		do {
			System.out.print("인원 수 : ");
			inwon = sc.nextInt();
		} while (inwon < 1 || inwon > 100);
		// 객체 배열 선언
		// Record 클래스의 배열을 인원수 만큼 생성
		re = new Record[inwon];
		// 단, 이 코드에서는 참조변수를 만든 것이지 인스턴스를 생성한 것은 아니다.
	}

	// 점수를 입력받아 계산하는 기능
	public void input() { // 총점, 평균까지 계산
		String[] title = { "국어 점수 : ", "영어 점수 : ", "수학 점수 : " };
		// 인원 수만큼 각 과목별 점수를 입력
		for (int i = 0; i < inwon; i++) {
			// Record 객체 배열을 인스턴스로 생성해야함
			re[i] = new Record();

			// 각 인원수별 이름을 입력받는다.
			System.out.print((i + 1) + "번째 학생 이름 입력 : ");
			re[i].name = sc.next();

			// 각 과목별 점수를 입력받는다.
			for (int j = 0; j < title.length; j++) {
				// 과목명을 출력한다.
				System.out.print(title[j]);
				re[i].score[j] = sc.nextInt();

				// 각 과목별 점수를 입력받아 누적시킨 후 총점 구하기
				re[i].tot += re[i].score[j];

			}
			// 평균을 구한
			re[i].avg = re[i].tot / 3.0;
		}
		display();
	}

	// 결과 출력
	public void display() {
		ranking();
		System.out.println();
		for (int i = 0; i < inwon; i++) {
			// 이름
			System.out.printf("%s", re[i].name);
			// 각 과목별 점수
			for (int j = 0; j < 3; j++) {
				System.out.printf("%3d", re[i].score[j]);
			}
			// 총점
			System.out.printf("%5d", re[i].tot);
			// 평균
			System.out.printf("%7.2f", re[i].avg);
			// 석차
			System.out.printf("%3d",re[i].rank);
			
			System.out.println();
		}
	}

	// 석차 계산 기능
	public void ranking() {
		int i, j;
		// 모든 학생의 성적을 1등으로 초기화
		for (i = 0; i < inwon; i++) {

			re[i].rank = 1;
		}
		// 석차 계산
		for(i = 0; i<inwon-1; i++) {
			for(j = 1; j<inwon; j++) {
				if(re[i].avg > re[j].avg) {
					re[j].rank++;
				} else if(re[i].avg > re[j].avg) {
					re[i].rank++;
					
				}
			}
		}
	}
}
