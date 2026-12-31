package com.abstractex;

public class AbstractExam extends AbstractEx02 {

	public static void main(String[] args) {
		AbstractExam ae = new AbstractExam();
		System.out.println(ae.getA());
		System.out.println(ae.getStr());
	}

	@Override
	public String getStr() {
		return str;
	}
}
