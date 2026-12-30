package com.polyexam;

import java.util.Vector;

public class BuyerVector { // 고객
	int money = 1000;
	int bonusPoint = 0;

	// 구입한 제품을 저장하는데 사용할 Vector 개게 선언
	Vector item = new Vector();

	// 구매 기능
	public void buy(Product p) {

		if (money < p.price) {
			System.out.println("잔액이 부족하여 물건을 살 수 없습니다.");
			return;
		}

		money -= p.price;
		bonusPoint += p.bonusPoint;

		// 구입한 제품을 Vector 객체에 저장
		item.add(p);

		System.out.println(p + "을/를 구입하였습니다.");
	}

	// 환불 기능
	public void refund(Product p) {

		// Vector 객체에서 해당 제품 제거
		if (item.remove(p)) {

			money += p.price;
			bonusPoint -= p.bonusPoint;

			System.out.println(p + "을/를 반품 하셨습니다.");

		} else {

			System.out.println("구입한 제품 중 해당 제품이 없습니다.");
		}
	}

	// 구매 내역 요약
	public void summary() {

		int sum = 0;
		String itemList = "";

		// Vector가 비어 있는지 확인
		if (item.isEmpty()) {
			System.out.println("구입하신 제품이 없습니다.");
			return;
		}

		// 구입한 제품의 총 가격과 목록을 만듦
		for (int i = 0; i < item.size(); i++) {

			Product p = (Product) item.get(i);

			sum += p.price;
			itemList += (i == 0) ? "" + p : ", " + p;
		}

		System.out.println("구입하신 물품의 총금액은 " + sum + "만원 입니다.");
		System.out.println("구입하신 제품은 " + itemList + "입니다.");
	}
}
