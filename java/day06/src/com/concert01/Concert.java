package com.concert01;

import java.util.*;

class Seat {
	// 필드
	private String name; // 예약자명

	// 메서드
	public void reserve(String name) {
		this.name = name;
	}

	public boolean isOccupied() {
		return name != null;
	}

	public boolean match(String name) {
		return isOccupied() && this.name.equals(name);
	}

	public void cancel() {
		this.name = null;
	}

	public String getName() {
		return name;
	}
}

class Group {
	// 필드
	private char type; // 좌석 등급 인스턴스 변수 생성
	private Seat[] seats; // 좌석 객체 배열 인스턴스변수 생성

	public Group(char type, int num) {
		this.type = type;
		this.seats = new Seat[num];
		for (int i = 0; i < seats.length; i++) {
			seats[i] = new Seat();
		}
	}

	// 등급의 좌석예약
	public boolean reserve(String name, int num) {
		if (num < 1 || num > seats.length) {
			System.out.println("좌석 번호가 올바르지 않습니다.");
			return false;
		}
		num = num - 1;
		if (seats[num].isOccupied()) {
			return false;
		}
		seats[num].reserve(name);
		return true;
	}

	public void search() {
		System.out.print(type + " : ");
		for (int i = 0; i < seats.length; i++) {
			if (seats[i].isOccupied()) {
				System.out.print(seats[i].getName() + " ");
			} else {
				System.out.print("--- ");
			}
		}
		System.out.println();
	}

	public boolean cancel(String name) {
		for (int i = 0; i < seats.length; i++) {
			if (seats[i].match(name)) {
				seats[i].cancel();
				return true;
			}
		}
		return false;
	}
}

class Concert {
	// 필드
	private String hallname;
	private Scanner sc = new Scanner(System.in);

	// 좌석 등급 객체 배열 선언
	Group[] group = new Group[3];

	// 생성자
	public Concert(String hallname) {
		this.hallname = hallname;
		group[0] = new Group('S', 10);
		group[1] = new Group('A', 10);
		group[2] = new Group('B', 10);
	}

	// 메서드
	public void reserve() {
		int n = 0;
		while (true) {
			System.out.print("좌석구분 S(1), A(2), B(3) => ");
			n = sc.nextInt(); // 좌석 등급 번호 입력받기
			if (n < 1 || n > 3) {
				System.out.print("올바르지 않은 번호입니다.");
			} else {
				group[n - 1].search();
				break;
			}
		}

		// 예약자 이름
		System.out.print("이름 : ");
		String name = sc.next();

		// 좌석 번호
		while (true) {
			System.out.print("좌석 번호 : ");
			int num = sc.nextInt();
			if (group[n - 1].reserve(name, num)) {
				System.out.println("예약이 완료되었습니다.");
				break;
			}
		}
	}

	public void search() {
		group[0].search();
		group[1].search();
		group[2].search();
		System.out.println(">>>>>>>>>>>>>>> 조회가 완료되었습니다. <<<<<<<<<<<<<<<");
	}

	public void cancel() {
		System.out.print("이름 : ");
		String name = sc.next();
		for (int i = 0; i < group.length; i++) {
			if (group[i].cancel(name)) {
				System.out.println("취소가 완료되었습니다.");
				return;
			}
		}
		System.out.println("예약자를 찾지 못했습니다.");
	}

	public void finish() {
		System.out.println("프로그램을 종료합니다.");
	};

	public void run() {
		System.out.println(hallname + " 예약 프로그램");
		// 무한 반복문, 종료조건 4번
		while (true) {
			System.out.print("예약:1, 조회:2, 취소:3, 종료:4  => ");
			int n = sc.nextInt();
			switch (n) {
			case 1:
				reserve();
				break;
			case 2:
				search();
				break;
			case 3:
				cancel();
				break;
			case 4:
				finish();
				return;
			default:
				System.out.println("숫자를 다시 입력해주세요.");
				break;
			}
		}
	};
}
