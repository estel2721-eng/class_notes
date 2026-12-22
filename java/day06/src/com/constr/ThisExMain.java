package com.constr;

public class ThisExMain {

	public static void main(String[] args) {
		ThisEx t = new ThisEx();
		ThisEx t1 = new ThisEx("나길동");
		ThisEx t2 = new ThisEx("다길동", "222222-2222222");
		ThisEx t3 = new ThisEx("라길동");
		
		System.out.println("이름 : " + t.getName());
		System.out.println("주민번호 : " + t.getJumin());
		System.out.println("전화번호 : " + t.getTel());
		System.out.println();
		System.out.println("이름 : " + t1.getName());
		System.out.println("주민번호 : " + t1.getJumin());
		System.out.println("전화번호 : " + t1.getTel());
		System.out.println();
		System.out.println("이름 : " + t2.getName());
		System.out.println("주민번호 : " + t2.getJumin());
		System.out.println("전화번호 : " + t2.getTel());
		System.out.println();
		System.out.println("이름 : " + t3.getName());
		System.out.println("주민번호 : " + t3.getJumin());
		System.out.println("전화번호 : " + t3.getTel());
	}

}
