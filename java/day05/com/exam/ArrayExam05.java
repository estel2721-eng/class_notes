package com.exam;

/*
 * 길이가 10인 배열에 0 과 9 사이의 임의의 값으로 채운 다음
 * 버블 정렬을 이용하여 크기순으로 정렬하는 프로그램을 구현하시오.
 * 
 * 1 2 3 4 5 크기순 정렬
 * 두 개 비교해서 자리 바꾸기 Swap 활용 -> 작은 수가 맨 왼쪽
 * 
 */

public class ArrayExam05 {

	public static void main(String[] args) {
		int[] arr = new int[10];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 10);
			// 랜덤으로 생성한 값을 배열에 저장한다.
			System.out.print(arr[i] + " ");
		}

		System.out.println();
		
		//배열의 길이보다 한 번 적게 정렬해도 충분
		for (int i = 0; i < arr.length - 1; i++) {
			// 자리가 바뀌었을 때 체크한다.
			boolean change = false;
			
			//arr[j + 1]이 배열의 인덱스 범위를 벗어나지 않도록
			for (int j = 0; j < arr.length - 1; j++) {
				// arr[j]값과 옆에 있는 값 arr[j+1] 과 비교
				// 왼쪽에 위치한 값이 더 크면 서로 자리 교환
				if (arr[j] > arr[j + 1]) {
					// swap
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					change = true; // 자리가 바뀜
				}
			}

			// 한 회차가 끝날 때마다 배열 전체 출력
			System.out.print((i + 1) + "회차 : ");

			for (int k = 0; k < arr.length; k++) {
				System.out.print(arr[k] + " ");
			}

			System.out.println();

			if (!change) {
				break; // 자리 바꿈이 일어나지 않았으므로 반복문을 탈출한다.
			}
		}
	}

}
