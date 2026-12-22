package com.sungjuk;

public class OverloadingEx {

	public void getLength(int n) {
		String s = String.valueOf(n);
		getLength(s);
	}

	public void getLength(float n) {
		String s = String.valueOf(n);
		getLength(s);
	}

	public void getLength(String str) {
		System.out.println("입력한 값의 길이 : " + str.length());
	}

	public static void main(String[] args) {
		OverloadingEx oe = new OverloadingEx();

		oe.getLength(1000);
		oe.getLength(3.14f);
		oe.getLength("10000");
	}
}