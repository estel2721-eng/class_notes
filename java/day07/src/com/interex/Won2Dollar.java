package com.interex;

/*
 * 
 * Coverter 클래스를 상속받아 원화를 달러로 변환하는 Won2Dollar 클래스를 구현하시오
 * 
 * 결과
 * 원 입력 : 24000
 * 변환 결과 : 20.00 달러입니다.
 * 
 * 
 */

public class Won2Dollar extends Converter {

	public Won2Dollar(double ratio) {
		this.ratio = ratio;
	}

	@Override
	protected double convert(double src) {
		return src / ratio;
	}

	@Override
	protected String getSrcString() {
		return "원";
	}

	@Override
	protected String getDestString() {
		return "달러";
	}

	public static void main(String[] args) {
		Won2Dollar w = new Won2Dollar(1200);
		w.run();
	}
}
