package com.whileex;

/*
 * 1콜라 2사이다 3마운틴듀 4초코송이 5에이스 6웨하스가 나오는 
 * 자판기 프로그램을 구현하시오
 * 단, 0 번을 선택하면 프로그램을 종료함
 * 이외의 메뉴를 선택하면 "선택하신 상품이 없습니다."
 * 
 * 결과
 * 콜라-1, 사이다-2, 마운틴듀-3, 초코송이-4, 에이스-5, 웨하스-6 (종료:0) : 3 마운틴
 */
import java.util.*;

public class WhileEx06 {
	/*
	 * public static void main(String[] args) { Scanner sc = new Scanner(System.in);
	 * int n;
	 * 
	 * do { System.out.print("콜라-1, 사이다-2, 마운틴듀-3, 초코송이-4, 에이스-5, 웨하스-6 (종료:0) : ");
	 * n = sc.nextInt();
	 * 
	 * switch (n) { case 1: System.out.println("1 콜라"); break; case 2:
	 * System.out.println("2 사이다"); break; case 3: System.out.println("3 마운틴듀");
	 * break; case 4: System.out.println("4 초코송이"); break; case 5:
	 * System.out.println("5 에이스"); break; case 6: System.out.
	 * println("콜라-1, 사이다-2, 마운틴듀-3, 초코송이-4, 에이스-5, 웨하스-6 (종료:0) : \n 6 웨하스");
	 * break; case 0: System.out.println("종료 : 0"); break;
	 * 
	 * default: System.out.println("선택한 상품이 없습니다."); } } while (n != 0); }
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("콜라-1, 사이다-2, 마운틴듀-3, 초코송이-4, 에이스-5, 웨하스-6 (종료:0) : ");
			int n = sc.nextInt();
			String str = " ";
			
			switch (n) {
			case 0:
				str = "자판기 프로그램을 종료합니다.";
				return;
			case 1:
				str = "콜라";
				break;
			case 2:
				str = "사이다";
				break;
			case 3:
				str = "마운틴듀";
				break;
			case 4:
				str = "초코송이";
				break;
			case 5:
				str = "에이스";
				break;
			case 6:
				str = "웨하스";
				break;
			default:
				str = "선택하신 상품이 없습니다.";
			}
			System.out.println(str);
		}
	}

}
