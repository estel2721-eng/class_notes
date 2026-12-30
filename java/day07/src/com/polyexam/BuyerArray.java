package com.polyexam;

public class BuyerArray {
	int money = 1000;
	int bonusPoint = 0;

	// 구매한 제품을 저장하기 위한 객체 배열을 선언
	Product[] item = new Product[10];

	int i; // Product 배열에 사용할 변수

	public void buy(Product p) {
		if (i == item.length) {
			System.out.println("더 이상 제품을 저장할 수 없습니다.");
			return;
		}

		money -= p.price;
		bonusPoint += p.bonusPoint;

		item[i++] = p;

		System.out.println(p + "을/를 구입하셨습니다.");
	}

	// 구입한 물건에 대한 정보 요약
	public void summary() {

		int sum = 0;
		String itemList = "";

		for (int i = 0; i < item.length; i++) {

			if (item[i] == null)
				break;

			sum += item[i].price;
			itemList += (i == 0) ? " " + item[i] : ", " + item[i];
		}

		System.out.println("구입한 제품의 총액은 " + sum + "만원 입니다.");
		System.out.println("구입한 제품 목록은 " + itemList + "입니다.");
	}
}
