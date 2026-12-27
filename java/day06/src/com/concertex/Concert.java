package com.concertex;

import java.util.*;

class Seat {
	// 필드
	private String name;

	public void reserve(String name) {
		this.name = name;
	}

	public void cancel() {
		// 취소 시 name 값을 null 로 변경
		this.name = null;
	}

	public boolean isOccupied() {
		if (this.name != null) {
			// 이름이 null 값이 아니면 true
			return true;
		} else {
			// 이름이 null 값이면 false
			return false;
		}
	}

	public boolean match(String name) {
		if (isOccupied()) {
			if (this.name.equals(name)) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	public String getName() {
		return this.name;
	}
}

class Group {
	// 좌석 타입
	private char type;
	// 좌석 배열
	private Seat[] seats;

	// 생성자
	public Group(char type, int num) {
		this.type = type;
		this.seats = new Seat[num];
		for (int i = 0; i < num; i++) {
			this.seats[i] = new Seat();
		}
	}

	// 메소드
	public void search() {
		// Group에 저장된 좌석 등급 출력
		System.out.print(type + " : ");

		// for문으로 seats 배열 순회
		for (int i = 0; i < seats.length; i++) {
			// 예약되지 않은 좌석이면 "---" 출력
			if (!seats[i].isOccupied()) {
				System.out.print("--- ");
				// 예약된 좌석이라면 getName() 출력
			} else {
				System.out.print(seats[i].getName() + " ");
			}
		}
		System.out.println();
	}

	public void reserve(String name, int num) {
		// 예약자 이름과 좌석 번호
		if (num <= 0 || num > seats.length) {
			System.out.println("좌석을 다시 선택해 주세요.");
		} else {
			num = num - 1;
			if (!seats[num].isOccupied()) {
				seats[num].reserve(name);
			} else {
				System.out.println("해당 좌석은 선택이 불가합니다.");
			}
		}
	}

	public boolean cancel(String name) {
		// for문으로 seats 배열 순회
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

	// 콘서트 이름을 저장할 필드
	private String hallName;
	// 그룹을 객체 배열로 선언
	private Group[] group = new Group[3];
	// 입력 스캐너 객체
	private Scanner sc = new Scanner(System.in);;

	// 생성자
	public Concert(String hallName) {
		this.hallName = hallName;
		System.out.println(hallName + " 예약프로그램");
		group[0] = new Group('S', 10);
		group[1] = new Group('A', 10);
		group[2] = new Group('B', 10);
	}

	public void reserve() {
		// 좌석타입, 예약자 이름, 좌석 번호 입력
		int n = 0;
		while (true) {
			System.out.print("좌석등급선택 S:1, A:2, B:3 => ");
			n = sc.nextInt();

			if (n != 1 && n != 2 && n != 3) {
				System.out.println("좌석을 다시 선택해 주세요");
			} else {
				break;
			}
		}

		// 선택한 등급의 좌석 현황 출력
		group[n - 1].search();

		// 예약자 이름 입력받기
		System.out.print("이름 : ");
		String name = sc.next();

		// 좌석 번호 입력받기
		System.out.print("번호 : ");
		int num = sc.nextInt();
		// 선택한 Group 객체에 예약 요청하기
		group[n - 1].reserve(name, num);
		
		System.out.println(">>>>>>>>>>>>>>> 예약을 완료하였습니다. <<<<<<<<<<<<<<<");
	}

	public void search() {
		for (int i = 0; i < group.length; i++) {
			group[i].search();
		}
		System.out.println(">>>>>>>>>>>>>>> 조회를 완료하였습니다. <<<<<<<<<<<<<<<");
	}

	public void cancel() {
		// 전체 좌석 현황 출력
		search();
		// 취소할 예약자 이름 입력
		System.out.print("이름 : ");
		String name = sc.next();
		// Group 배열 순회
		for (int i = 0; i < group.length; i++) {
			if (group[i].cancel(name)) {
				// true라면 성공 메시지 출력 후 메소드 종료
				System.out.println("취소가 완료되었습니다.");
				return;
			}
		}
		// 모든 Group에서 찾지 못했다면 실패 메시지 출력
		System.out.println("해당 이름의 예약자가 없습니다.");
	}

	public static void finish() {
		System.out.println("프로그램을 종료합니다.");
		return;
	}

	public void run() {
		while (true) {
			System.out.print("예약:1, 조회:2, 취소:3, 종료:4 => ");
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
				System.out.println("번호를 다시 입력해주세요");
				break;
			}
		}
	}

}
