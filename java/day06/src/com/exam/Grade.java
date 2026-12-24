package com.exam;

public class Grade {
	
	//멤버 필드
	private int kor;
	private int eng;
	private int mat;

	//생성자
	public Grade() {

	};
	
	public Grade(int kor, int eng, int mat) {
		this.kor = kor;
		this.eng = eng;
		this.mat = mat;
	}

	public double average() {
		return (float) (kor + eng + mat) / 3.0f;
	}
}
