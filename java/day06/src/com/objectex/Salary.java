package com.objectex;

public class Salary {

	private int pay;
	
	// Setter : 금액 저장
	public void setPay(int pay, String password) {
		if (password.equals("1234")) {
			this.pay = pay;
		}
	}

	// Getter : 저장된 금액 반환
	public int getPay() {
		return pay;
	}
}
