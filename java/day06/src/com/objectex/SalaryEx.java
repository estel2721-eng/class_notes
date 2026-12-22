package com.objectex;

public class SalaryEx {
	public static void main(String[] args) {
		Salary salary = new Salary();
		// salary.pay = 10000;
		salary.setPay(10000, "1234");
		System.out.println("나의 계좌에 입금된 금액은 " + salary.getPay() + "원 입니다.");
	}
}
