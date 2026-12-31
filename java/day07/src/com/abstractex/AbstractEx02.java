package com.abstractex;

/*
 * 추상 클래스의 상속 관계
 * - 추상 클래스들 간에도 상속이 가능하다.
 * 일반 클래스들 간의 상속과 유사하지만 추상클래스들 간의 상속에서는
 * 상속받은 추상메소드들을 꼭 재정의할 필요는 없다.
 * 그냥 상속해 두었다가 언젠가 일반 클래스에 상속되었을 때
 * 재정의 하지 못했던 추상 메소드를 일반 클래스에서 재정의해서 사용하면 된다.
 * 
 */
public abstract class AbstractEx02 extends AbstractEx01 {

	@Override
	public int getA() { // 부모의 추상 메소드를 재정의 한 것
		return a;
	}

	public abstract String getStr(); // 자식 클래스의 추상메소드

}
