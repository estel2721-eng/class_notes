package com.polyexam;

public class polyEx01 {
	public static void main(String[] args) {
		Buyer b = new Buyer();
		// Tv tv = new Tv();
		// Computer computer = new Computer();
		// b.buy(tv);

		b.buy(new Tv());
		b.buy(new Computer());
	}
}
