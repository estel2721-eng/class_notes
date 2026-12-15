package com.array2;

/*
 * System.arraycopy(); // 메소드를 활용한 배열 복사
 * 
 * public static void arraycopy(Object src,
 *                           int srcPos,
 *                           Object dest,
 *                           int destPos,
 *                           int length)
 *                           
 * src		: 복사하고자 하는 원본 배열
 * srcPos 	: 원본 배열의 복사 시작 위치(인덱스)
 * dest 	: 복사될 배열(복사본)
 * destPos	: 복사가 시작될 위치
 * length	: 복사되는 배열의 인덱스 수(길이)
 * 
 * src - the source array.
 * srcPos - starting position in the source array.
 * dest - the destination array.
 * destPos - starting position in the destination data.
 * length - the number of array elements to be copied.
 * 
 */
public class ArrayEx07 {

	public static void main(String[] args) {
		String[] src = { "Java", "Database", "JSP", "Spring" };
		// Python, Network
		// 4 + 2 = 6
		String[] dest = new String[6];

//		dest[0] = "Python";
//		dest[1] = "Network";

		System.out.print("src 에 저장된 데이터 : ");

		//arraycopy 를 이용
		System.arraycopy(src, 0, dest, 2, 4);

		for (int i = 0; i < src.length; i++) {
			System.out.print(src[i] + "\t");
		}
		

		System.out.println();

		System.out.print("dest 에 저장된 데이터 : ");

		for (int i = 0; i < dest.length; i++) {
			System.out.print(dest[i] + "\t");
		}
	}

}
