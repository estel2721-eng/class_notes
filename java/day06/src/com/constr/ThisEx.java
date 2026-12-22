package com.constr;

/*
 * this와 this()
 *  - this 란 특정 객체 내에서 자신이 생성되었을 때의 주소 값 변수를 의미함
 *  - 객체의 주소는 생성 전까지는 모르기 때문에 객체 생성 후 자신의 주소값으로 바뀐다.
 *  - this() 는 현재 객체의 생성자를 의미함
 *  - 생성자 안에서 오버로딩(이름이 동일한 생성자)된 다른 생성자를 호출할 때 
 *    this()라는 키워드로 호출하면 됨
 */
public class ThisEx {

	// 멤버 변수 선언
	String name;
	String jumin;
	String tel;

	public ThisEx() {
		this.name = "가길동";
		this.jumin = "111111-2222222";
		tel = "010-1111-1111";
	}

	public ThisEx(String name) {
		this(); // 현재 생성자에서 다른 생성자를 호출할 경우 반드시 첫줄에 와야함
		this.name = name;
	}

	public ThisEx(String name, String jumin) {
		this(name);
		this.jumin = jumin;
	}

	public ThisEx(String name, String jumin, String tel) {
		this(name);
		this.jumin = jumin;
		this.tel = tel;
	}

	public String getName() {
		return name;
	}

	public String getJumin() {
		return jumin;
	}

	public String getTel() {
		return tel;
	}
}
