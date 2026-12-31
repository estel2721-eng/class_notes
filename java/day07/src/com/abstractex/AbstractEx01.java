package com.abstractex;

public abstract class AbstractEx01 {
	int a = 100;
	final String str = "abstract text"; // 상수

	public String getStr() { // 일반메소드
		return str;
	}

	public abstract int getA();
}
