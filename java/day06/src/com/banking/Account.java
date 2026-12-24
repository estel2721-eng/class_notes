package com.banking;

public class Account {
	private String name;
	private long balance; // 현재의 잔액

	public Account() {

	}

	public Account(String name) { // 생성자 오버로딩
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public long getBalance() {
		return balance;
	}

	// 입금 기능
	public void deposit(long amount) {
		balance += amount;
	}

	// 출금 기능
	// 출금 기능
	public void withdraw(long amount) {
		if (amount <= 0) {
			System.out.println("출금 금액이 올바르지 않습니다.");
		} else if (amount > balance) {
			System.out.println("잔액이 부족합니다.");
		} else {
			balance -= amount;
			System.out.println(amount + "원 출금되었습니다.");
		}
	}
}
