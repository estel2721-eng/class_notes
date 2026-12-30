package com.polyexam;

public class Buyer { // 제품을 사는 사람, 고객
	// 고객이 가지고 있는 금액
	int money = 1000;
	int bonusPoint = 0; // 포인트 점수

	public void buy(Product p) {
		if (money < p.price) {
			// 현재 가지고 있는 금액에 제품가격보다 작으면
			System.out.println("잔액이 부족하여 물건을 살 수 없습니다.");
		}
		money -= p.price;
		bonusPoint += p.bonusPoint;
		System.out.println(p + "을/를 구입하셨습니다.");
	}
}
