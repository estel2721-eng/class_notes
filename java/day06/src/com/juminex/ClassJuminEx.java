package com.juminex;

import java.io.*;
import java.util.*;

public class ClassJuminEx {
	// 멤버 필드 선언
	private BufferedReader br;
	private String name;
	private int[] jumin;
	private boolean right;

	public ClassJuminEx() {
		// 생성자 : 멤버 필드 초기화
		br = new BufferedReader(new InputStreamReader(System.in));
		name = "";
		jumin = new int[14];
		right = false;
	}

	public void setName() throws IOException {
		System.out.print("이름 : ");
		name = br.readLine();
	}

	public void setJumin() throws IOException {

		do {
			right = false; // 맞지 않을 경우
			System.out.print("주민번호 : ");
			for (int i = 0; i < jumin.length; i++) {
				// 문자로 입력받은 숫자를 실제 정수로 변환
				jumin[i] = System.in.read() - 48;
			}
			System.in.read(); // \r 처리
			System.in.read(); // \n 처리

			// 태어난 달
			int mon = jumin[2] * 10 + jumin[3];
			if (mon < 1 || mon > 12) {
				System.out.println("태어난 달은 1보다 작거나 12월보다 클 수 없습니다.");
				continue;
			}
			// 태어난 일
			int date = jumin[4] * 10 + jumin[5];
			if (date < 1 || date > 31) {
				System.out.println("태어난 달은 1보다 작거나31월보다 클 수 없습니다.");
				continue;
			}
			// 성별판정
			else if (jumin[7] != 9 && jumin[7] != 0 && jumin[7] != 1 && jumin[7] != 2 && jumin[7] != 3
					&& jumin[7] != 4) {
				System.out.println("성별을 나타내는 숫자는 9,0,1,2,3,4 중 하나여야 합니다.");
				continue;
			}
			// hap : 곱셈 결과의 누적 합계
			// cre : 각 숫자에 곱할 가중치
			// temp : 검증 계산 중간 결과
			int hap = 0, cre = 2;
			float temp = 0.0f, temp1 = 0.0f;
			for (int i = 0; i < jumin.length - 1; i++) {
				if (i == 6) {
					continue;
				}
				hap += jumin[i] * cre;
				cre++;
				if (cre == 10) {
					cre = 2;
				}
			}
			temp = (int) (hap / 11.0f) * 11.0f + 11.0f - hap;
			temp1 = temp - (int) (temp / 10.0f) * 10.0f;

			if (temp1 != jumin[13]) {
				System.out.println("주민번호가 올바르지 않습니다.");
				continue;
			}

			right = true; // 맞을 경우
		} while (!right);
	}

	public void display() {
		// 결과 출력
		System.out.println();
		System.out.println("이름 : " + name);
		System.out.print("주민번호 : ");

		for (int i = 0; i < jumin.length; i++) {
			if (i == 6) {
				System.out.print("-");
				continue;
			}
			System.out.print(jumin[i]);
		}

		System.out.println();
		System.out.print("생년월일 : ");
		int year = 0, month = 0, day = 0;
		switch (jumin[7]) {
		case 9:
		case 0:
			year = 1800;
			break;
		case 1:
		case 2:
			year = 1900;
			break;
		case 3:
		case 4:
			year = 2000;
			break;
		}

		year += jumin[0] * 10 + jumin[1];
		month += jumin[2] * 10 + jumin[3];
		day += jumin[4] * 10 + jumin[5];
		System.out.println(year + "년 " + month + "월 " + day + "일");

		// 성별
		System.out.print("성별 : ");
		System.out.println(jumin[7] % 2 == 0 ? "여성" : "남성");

		// 지역
		System.out.print("태어난 시도 : ");
		String area = "";

		switch (jumin[8]) {
		case 0:
			area = "서울";
			break;
		case 1:
			area = "경기,인천";
			break;
		case 2:
			area = "부산";
			break;
		case 3:
			area = "강원도";
			break;
		case 4:
			area = "충청도";
			break;
		case 5:
			area = "전라도";
			break;
		case 6:
			area = "대구,광주";
			break;
		case 7:
			area = "경북,경남";
			break;
		case 9:
			area = "제주도";
			break;
		}

		System.out.println(area);
		System.out.print("나이 : ");
		Calendar ca = Calendar.getInstance();
		int age = ca.get(Calendar.YEAR) - year + 1;
		System.out.print(age + "세");
	}
}
