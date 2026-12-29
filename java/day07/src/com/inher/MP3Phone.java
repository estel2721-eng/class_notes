package com.inher;

/*
 * 클래스 상속
 *  - 부모가 보유하고 있는 재산 중 일부를 자식이 물려받는 것을 의미함
 *  - 자바에서는 이런 클래스간의 다중 상속을 허용하지 않으므로 객체의 명확성을 높여준다.
 *  
 *  용어
 *  Base Class(기본 클래스), Super Class(슈퍼 클래스), Parent Class(부모 클래스)
 *  - 위의 용어들의 명칭을 동일하다.
 *  - 위의 뜻은 같은 의미이며, 이는 상송을 주기 위해 준비된 특정 클래스를 의미
 *  
 *  자식 클래스를 의미하는 용어
 *  Derivation class(유도 클래스) = Sub Class(하위클래스), Child Class (자식 클래스)
 *  - 위의 용어들의 명칭은 동일하다.
 *  - 위의 뜻은 같은 의미이며, 이것은 특정 클래스로부터 상속을 받아 새롭게 정의되는 클래스를 의미함
 *  
 *  클래스 상속의 정의하는 방법
 *  - 자바에서 상속이라는 것은 특정 클래스가 가지는 일부 속성과 기능을 
 *    다른 새로운 클래스에게 제공하기 위해 맺은 클래스들 간의 관계를 의미함 
 *    이는 super 클래스를 새로운 sub 클래스에서 extends 라는 예약어를 사용하여 
 *    서로 관계를 맺는다는 의미이다.
 *    
 *  클래스 상속의 중요성
 *  - 클래스 상속은 객체의 재사용이라는 장점뿐만이 아니라 코드의 간결성을 제공해주는 
 *    객체 지향적 언어의 장점과 중요한 특징을 의미함 그래서 잘 정의된 super 클래스가 있다면 
 *    sub 클래스의 작성이 간편해지고 개발시간이 단축된다는 아주 중요한 싱속에서의 장점을 갖고 있다.
 */
public class MP3Phone extends CellPhone { // Sub Class
	int size; // 저장용량

	public MP3Phone(String model, String num, int chord, int size) {
		this.model = model;
		number = num;
		this.chord = chord;
		this.size = size;
	}

	public void show() {
		System.out.println(
				model + " 회사의 전화번호는 " + number + "이고, " + "화음은 " + chord + "이고, 저장용량은 " + size + "인 MP3Player 입니다.");
	}
}
