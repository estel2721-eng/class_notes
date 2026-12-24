package com.exam;

import java.util.*;

class Circle {

    private double x, y;
    private double radius;

    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public void show() {
        System.out.println("(" + x + ", " + y + ") " + (int)radius);
    }
    
}

public class CircleManager {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 3개의 circle 객체배열 선언
        Circle[] c = new Circle[3];

        for(int i = 0; i < 3; i++) {
            System.out.printf("x, y, radius : ");
            // x값
            double x = sc.nextDouble();
            // y값
            double y = sc.nextDouble();
            // 반지름
            double radius = sc.nextDouble();
            // Circle 객체를 생성
            c[i] = new Circle(x, y, radius);
        }

        // 모든 Circle 객체를 출력
        for(int i = 0; i < 3; i++) {
            // 메소드 호출하여 출력
            c[i].show();
        }	

	}
}
