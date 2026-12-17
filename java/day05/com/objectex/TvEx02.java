package com.objectex;

public class TvEx02 {

	public static void main(String[] args) {
		Tv tv1 = new Tv();
		Tv tv2 = new Tv();

		// tv1 이 저장하고 있는 값(변수의 값이 아닌 주소값)을 tv2에 저장한다.
		// 하나의 객체를 여러 참조변수가 같이 공유해서 사용할 수 있다.

		tv1.channel = 7;
		tv2 = tv1; // t1 에 있는 걸 가르키고 있음

		System.out.println("tv1의 채널 값은 " + tv2.channel + "입니다.");
		System.out.println("tv1의 채널 값은 " + tv1.channel + "입니다.");

		//

	}

}
