package com.interex;

import java.util.*;

public abstract class Converter {
	abstract protected double convert(double src);

	abstract protected String getSrcString();

	abstract protected String getDestString();

	protected double ratio;

	public void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println(getSrcString() + "을 " + getDestString() + "로 환전");
		System.out.print("금액 입력 : ");
		double val = sc.nextDouble();
		double res = convert(val);
		System.out.printf("변환 결과 : %.2f %s입니다.%n", res, getDestString());
		sc.close();
	}
}
