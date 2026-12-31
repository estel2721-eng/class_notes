package com.inter;

public class Fighter extends Unit implements Fightable {
	@Override
	public void move(int x, int y) {

	}

	@Override
	public void attack(Unit u) {

	}


	public static void main(String[] args) {

		Fighter f = new Fighter();

		if (f instanceof Attackable) {
			System.out.println("f는 Attackable 인터페이스를 구현했습니다.");
		}

		if (f instanceof Object) {
			System.out.println("f는 Object 클래스의 자손입니다.");
		}
	}

}
