package com.polyexam;

public class PolyEx02 {
	public static void main(String[] args) {
		BuyerArray b = new BuyerArray();
		b.buy(new Tv());
		b.buy(new Computer());
		b.buy(new Audio());

		b.summary();
	}
}
