package com.exam;

import java.util.*;
public class Phonebook {

		private Scanner sc;
		private Phone[] pArray;
		
		public Phonebook() {
			sc = new Scanner(System.in);
		}
		
		public void read() {
			System.out.print("인원수 : ");
			int n = sc.nextInt();
			// 이름과 전화번호를 저장할 공간 할당
			// 객체 배열
			pArray = new Phone[n];
			
			// 이름과 전번을 입력
			for(int i = 0; i < n; i++) {
		        System.out.print("이름과 전번 입력(빈칸없이) : ");
		        String name = sc.next();
		        String tel = sc.next();

		        pArray[i] = new Phone(name, tel);
			}
			
			System.out.println("저장되었습니다.");
		}
		
		public String search(String name) {
			for(int i=0; i<pArray.length; i++) {
				// 배열에 저장된 이름이 내가 입력한 이름과 같으면 
				if(pArray[i].getName().equals(name)) {
					// 입력한 이름에 해당하는 전화번호를 리턴
					return pArray[i].getTel();
				}
				
			}
			return null; // 이름이 존재하니 않으면 null을 리턴함
		}
		
		public void run() {
		// 정보를 읽어옴
		read();
		// 메뉴 꾸미기
		while(true) {
			System.out.print("검색할 이름 : ");
			
			String name = sc.next();
			if(name.equals("그만")) {
				System.out.println("프로그램을 종료합니다.");
				return;
			}
			
			String tel = search(name);
			if(tel == null)
				System.out.println(name+ "이 없습니다. ");
			else {
				System.out.println(name+ "의 번호는 " +tel+ "입니다. ");
			}
		}
		}
		
	
	 public static void main(String[] args) {
	        Phonebook pb = new Phonebook();
	        pb.run();
	    }
	}

