package com.exam;

public class StringEx02 {
	public static void main(String[] args) {
		char[] hex = { 'C', 'A', 'F', 'E' };
		// C = 1100, A = 1010, F = 1111, E = 1110

		// 0 ~ 15 까지를 이진수로 변환하여 문자 배열에 저장
		String[] binary = {
	            "0000", "0001", "0010", "0011",
	            "0100", "0101", "0110", "0111",
	            "1000","1001", "1010", "1011",
	            "1100", "1101", "1110", "1111"
	        };

		String str = " ";

		for (int i = 0; i < hex.length; i++) {
			if (hex[i] >= '0' && hex[i] <= '9') { // '0' ~ '9' 사이
				str += binary[hex[i] - '0'];
			} else { // A ~ F 일때
				str += binary[hex[i] - 'A' + 10]; // 'A' 이상 알파벳 문자
				// C - A + 10 = 12
			}
		}
		
//		'A' - 'A' = 0 -> + 10 -> 10
//		'B' - 'A' = 1 -> + 10 -> 11
//		'C' - 'A' = 2 -> + 10 -> 12
//		'D' - 'A' = 3 -> + 10 -> 13
//		'E' - 'A' = 4 -> + 10 -> 14
//		'F' - 'A' = 5 -> + 10 -> 15

		System.out.println("hex : " + new String(hex));
		System.out.println("binary : " + str);
	}
}
