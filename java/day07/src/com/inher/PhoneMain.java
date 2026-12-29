package com.inher;

public class PhoneMain {
	public static void main(String[] args) {
		MP3Phone mp = new MP3Phone("Samsung", "010-1234-1234", 7, 64);
		CellPhone3G c3 = new CellPhone3G();
		mp.show();
		c3.call();
	}
}
