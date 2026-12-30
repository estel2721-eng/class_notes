package com.polymorphism;

public class SonEx extends ParentEx {
	int foo = 7;

	@Override
	public int getNumber(int a) {
		return a + 2;
	}

	public static void main(String[] args) {
		ParentEx pe = new SonEx();
		ParentEx pe1 = new SonEx();
		ParentEx pe2 = new SonEx();

		System.out.println(pe.getNumber(0));
		System.out.println(pe.foo);
	}
}
