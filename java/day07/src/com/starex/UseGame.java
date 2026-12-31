package com.starex;

public class UseGame {
	public static void main(String[] args) {
		Unit[] u = new Unit[3];
		u[0] = new Marine();
		u[0] = new SeigeTank();
		u[0] = new Dropship();

		for (int i = 0; i < u.length; i++) {
			System.out.println("--------------------");
			// 모든 유닛을 한 곳으로 집결
			u[i].move(100, 200);
			u[i].message();
			System.out.println("--------------------");
		}
	}
}
