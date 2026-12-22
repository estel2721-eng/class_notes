package com.objectex;

public class TvEx03 {
	public static void main(String[] args) {
		// 배열의 길이 3인 Tv 객체 배열 선언
		Tv[] tvArr = new Tv[3]; // Tv tv1, tv2, tv3
		/*
		 * tvArr[0] = new Tv(); tvArr[1] = new Tv(); tvArr[2] = new Tv();
		 */

		// 많은 객체를 다룰 경우 반복문을 사용하면 편리하다.
		for (int i = 0; i < tvArr.length; i++) {
			tvArr[i] = new Tv();
			tvArr[i].channel = i + 10;
		}

		for (int i = 0; i < tvArr.length; i++) {
			tvArr[i].channelUp();
			System.out.printf("tvArr[%d].channel : %d%n", i, tvArr[i].channel);
		}

	}
}
