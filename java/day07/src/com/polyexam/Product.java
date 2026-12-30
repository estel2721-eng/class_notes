package com.polyexam;

public class Product { // 제품

	int price; // 제품의 가격
	int bonusPoint; // 제품 구매시 제공하는 포인트 점수

	public Product(int price) {
		this.price = price;
		bonusPoint = (int) (price / 10.0);
		// 제품 가격의 10%에 해당하는 보너스 ㅓㅈㅁ수
	}

	public Product() {
		price = 0;
		bonusPoint = 0;
	}
}
