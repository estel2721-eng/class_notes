package com.banking;

import java.io.*;

public class BankMain {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String strWork = "";
		Account na = new Account("가길동");
		int menu;

		// 1. 입금, 2. 출금, 3. 잔액조회, 0. 종료
		do {
			System.out.println("작업 업무를 선택하세요.");
			System.out.println("======================");
			System.out.println("입금1|출금2|잔액조회3|종료0");
//			System.out.println("입금 ======> 1");
//			System.out.println("출금 ======> 2");
//			System.out.println("잔액조회 ===> 3");
//			System.out.println("종료 ======> 0");
			System.out.println("======================");
			System.out.print("업무번호를 선택해 주세요 : ");

			strWork = br.readLine();
			menu = 0;
			if (strWork != null) {
				menu = Integer.parseInt(strWork);
			} else {
				System.out.println("업무 내용이 입력되지 않았습니다.");
				System.exit(0);
			}

			switch (menu) {
			case 0:
				System.out.println("프로그램을 종료합니다.");
				// System.exit(0);
				return;
			case 1:
				System.out.println("======================");
				System.out.print("입금할 금액 : ");
				String strdepositIn = br.readLine();
				long depositLong = Long.parseLong(strdepositIn);
				na.deposit(depositLong);
				break;
			case 2:
				System.out.println("======================");
				System.out.print("출금할 금액 : ");
				String strwithdrawIn = br.readLine();
				long withdrawLong = Long.parseLong(strwithdrawIn);
				na.withdraw(withdrawLong);
				break;
			case 3:
				System.out.println(na.getName() + "님의 현재 잔액은 " + na.getBalance() + "원 입니다.");
				break;
			default:
				System.out.println("업무는 0 ~ 3 사이입니다.");
				break;
			}
		} while (!strWork.equals("0"));
	}

}
