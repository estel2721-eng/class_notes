package com.concert02;

import java.util.*;

class Seat {
	// 필드
	private String name;

	// 메서드

	// null 이 아니면 isOccupied 는 true
	public boolean isOccupied() {
		return name != null;
	}

	// 인자값이 기존 이름과 같으면 match 는 true
	public boolean match(String name) {
		return isOccupied() && this.name.equals(name);
	}

	public void cancel() {
		this.name = null;
	}

	public void reserve(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

}

class Group {
	// 필드
	private char type;
	private Seat[] seats; // 배열 참조변수 선언

	// 생성자
	public Group(char type, int num) {
		this.type = type;
		seats = new Seat[num]; // 객체를 참조할 수 있는 공간 생성
		for (int i = 0; i < seats.length; i++) {
			// 개별 Seat 객체 생성하여 생성한 객체의 참조값을 배열에 저장
			seats[i] = new Seat();
		}
	}

	// 메서드
	public boolean reserve(String name, int num) {
		if (!seats[num].isOccupied()) {
			seats[num].reserve(name);
			System.out.println("예약이 완료되었습니다.");
			return true;
		} else {
			System.out.println("이미 예약된 좌석입니다.");
			return false;
		}
	}

	public void search() {
		System.out.print(type + " : ");
		for (int i = 0; i < seats.length; i++) {
			if (!seats[i].isOccupied()) {
				System.out.print("--- ");
			} else {
				System.out.print(seats[i].getName() + " ");
			}
		}
		System.out.println();
	}

	public boolean cancel(String name) {
		for (int i = 0; i < seats.length; i++) {
			if (seats[i].match(name)) {
				seats[i].cancel();
				System.out.println("예약이 취소되었습니다.");
				return true;
			}
		}
		return false;
	}
}

class Concert {
	// 필드
	private String hallname;
	private int num;
	private Scanner sc = new Scanner(System.in);
	private Group[] group = new Group[3];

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
			n = sc.nextInt();
			if (n < 1 || n > 3) {
				System.out.println("좌석 번호가 올바르지 않습니다.");
			} else {
				group[n - 1].search();
				break;
			}
		}

		// 이름 입력받기
		System.out.print("이름 : ");
		String name = sc.next();

		// 번호 입력받기
		while (true) {
			System.out.print("번호 : ");
			num = sc.nextInt();
			if (num < 1 || num > 10) {
				System.out.println("좌석 번호가 올바르지 않습니다.");
			} else {
				num = num - 1;
				if (group[n - 1].reserve(name, num)) {
					break;
				} else {
					System.out.println("번호를 다시 입력해주세요");
				}
			}
		}

	}

	public void search() {
		group[0].search();
		group[1].search();
		group[2].search();
		System.out.println(">>>>>>>>>> 조회가 완료되었습니다. <<<<<<<<<<");
	}

	public void cancel() {
		System.out.print("이름 : ");
		String name = sc.next();

		for (int i = 0; i < group.length; i++) {
			if (group[i].cancel(name)) {
				return;
			}
		}
		System.out.println("예약자명이 없습니다.");
	}

	public void finish() {
		System.out.println("프로그램을 종료합니다.");
		return;
	}

	public void run() {
		System.out.println(hallname + " 예약 프로그램");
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
				System.out.println("번호를 다시 선택해주세요.");
				break;
			}
		}
	}
}
