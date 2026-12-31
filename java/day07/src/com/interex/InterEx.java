package com.interex;

public class InterEx {

	public static void main(String[] args) {
		SamsungPhone s = new SamsungPhone();
		s.printLogo();
		s.sendCall();
		s.receiveCall();
		s.flash();
		s.sendSMS();
		s.receiveSMS();
		s.play();
		s.stop();
		System.out.println("3과 5를 더하면 " + s.calculate(3, 5));
		s.schedule();
	}
}
