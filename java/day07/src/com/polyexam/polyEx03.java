package com.polyexam;

public class polyEx03 {
	public static void main(String[] args) {
		BuyerVector b = new BuyerVector();
		Tv tv = new Tv();
		Computer com = new Computer();
		Audio aud = new Audio();

		b.buy(tv);
		b.buy(com);
		b.buy(aud);
		b.summary();
		System.out.println();
	}
}
