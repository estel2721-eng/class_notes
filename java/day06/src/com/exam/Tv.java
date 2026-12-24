package com.exam;

/*
 * 아래의 main() 메소드를 실행하였을 때의 결과가 출력되도록 
 */
public class Tv {
	private String name;
	private int year;
	private int inch;

	public Tv() {
	};

	public Tv(String name, int year, int inch) {
		this.name = name;
		this.year = year;
		this.inch = inch;
	}

	public void show() {
		System.out.println(name + "에서 만든 " + year + "년형 " + inch + "인치 TV");
	}
}
