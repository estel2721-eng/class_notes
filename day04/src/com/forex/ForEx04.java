package com.forex;

/*
 * for 문을 활용하여 1~10까지 덧셈으로 표시하고 합을 구하는 프로그램을 구현하시오
 * 결과 1+2+3+4+5+6+7+8+9+10=55
 * 
 */
public class ForEx04 {
	public static void main(String[] args) {
		int sum = 0;
		for(int i=1;i<=10;i++) {
			sum += i;
			System.out.printf("%d",i);
			if(i==10) {
				System.out.printf("=%d",sum);
			}else {
				System.out.printf("+");
			}
		}
	}
}
