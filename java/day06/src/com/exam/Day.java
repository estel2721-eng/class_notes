package com.exam;
// 하루의 할일을 
/*
 *   [결과]
 *   이번달 스케줄 관리 프로그램
 *   할일(입력 : 1, 보기 : 2, 종료 : 3) : 1
 *   날짜(1~30) : 1
 *   할일(빈칸없이 입력): 자바공부
 *   
 *   할일(입력 : 1, 보기 : 2, 종료 : 3) : 2
 *   날짜(1~30): 1
 *   1일의 할 일은 자바공부입니다
 *   
 *   할일(입력 : 1, 보기 : 2, 종료 : 3) : 3
 *   프로그램을 종료합니다.
 *   
 *   미소드며이 생성자, 입력(input), 보기(view), 종료(finish), 실행은 run() 메소드 
 *   main() 함수에서 run()메소드를 호출하여 실행하면 됨
 */
class Day {
	private String work; //하루의 할일을 저장하는 변수
	
	public void set(String work) {
		this.work = work;
	}
	
	public String get() {
		return work;
	}

	 public void show() {
	    if(work == null) {
	        System.out.println("할 일이 없습니다.");
	    } else {
	        System.out.println(work+ "입니다. ");
	    }
	}	

	}
