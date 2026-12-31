package com.inter;

/*
 * 인터페이스 상속
 * 인터페이스로부터만 상속 받을 수 있으며, 클래스와는 달리
 * 다중 상속, 즉 여러개의 인터페이스를 상속받는 것이 가능하다.
 * 
 */
public interface Fightable extends Movable, Attackable {

	@Override
	default void attack(Unit u) {

	}

	@Override
	default void move(int x, int y) {

	}
}
