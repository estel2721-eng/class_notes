package com.inter;

public class InterfaceEx implements InterEx {

	public static void main(String[] args) {
		InterfaceEx i = new InterfaceEx();
		System.out.println(i.getA());
	}

	@Override
	public int getA() {
		return A;
	}
}
