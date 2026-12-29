package com.inher;

public class Student extends Person{

	public void set() {
		// Person 을 상속받아 각 멤버필드에 값을 저장
		age = 30; // 부모클래스에 접근제한자가 default 이기 때문에 접근가능
		name = "홍길동"; // public 접근제한자 이기 때문에 접근 가능
		height = 170; 
		// weight = 60;
		setWeight(60); // private 접근제한자는 set/get 메소드를 통해서 접근이 가능함
		
	}
	
	public void print() {
		System.out.println("나이 : "+ age);
		System.out.println("이름 : "+ name);
		System.out.println("키 : "+ height);
		System.out.println("체중 : "+ getWeight());
	}
}
