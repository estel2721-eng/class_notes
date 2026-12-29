package com.inherex;

class Tv {
	private int size;

	public Tv(int size) {
		this.size = size;
	}

	protected int getSize() {
		return size;
	}
}

class ColorTV extends Tv {
	private int color;

	public ColorTV(int size, int color) {
		super(size);
		this.color = color;
	}

	public void display() {
		System.out.println(getSize() + "인치 " + color + " 컬러");
	}
}

class IPTV extends ColorTV {
	private String ip;

	public IPTV(String ip, int size, int color) {
		super(size, color);
		this.ip = ip;
	}

	@Override
	public void display() {
		System.out.println("나의 IPTV는 " + ip + " 주소의 " + getSize() + "인치");
	}

	public static void main(String[] args) {
		IPTV it = new IPTV("192.1.1.2", 32, 1024);
		it.display();
	}
}