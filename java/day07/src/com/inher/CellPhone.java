package com.inher;

public class CellPhone { // 부모 클래스 -> Super Class
	String model; // 제품 모델
	String number; // 제품 넘버
	int chord; //

	public void call() {
		System.out.println("음성통화 중입니다.");
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String n) {
		this.number = n;
	}

}
