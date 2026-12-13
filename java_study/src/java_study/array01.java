package java_study;

/*
 * 국어, 영어, 수학, 세 과목을 배열에 저장하고
 * 각 과목별로 점수를 입력받아 배열에 저장한 후 출력하는 
 * 프로그램을 구현하시오.
 * 
 */
import java.util.*;

public class array01 {
	public static void main(String[] args) {

		// 입력받기
		Scanner sc = new Scanner(System.in);

		// 국어 수학 영어
		String[] arr = { "국어", "수학", "영어" };
		// 0 : 국어 , 1 : 수학 , 2 : 영어

		// 첫번째 두번째 세번째 학생
		String[] person = { "첫번째 학생", "두번째 학생", "세번째 학생" };
		// 0 : 첫번째 , 1 : 두번째 , 2 : 세번째

		// 국어점수 수학점수 영어점수 총점 을 저장할 배열 생성
		int[][] score = new int[person.length][arr.length + 1];
		// 0 : 국어점수 , 1 : 수학점수, 2 : 영어점수 , 3 : 총점

		// 평균을 저장할 배열 (1차원 배열)
		float[] avg = new float[person.length]; // 인간 수랑 같으니까

		// k 이게 사람
		for (int k = 0; k < person.length; k++) {
			System.out.println(person[k]);
			// i 이게 과목
			for (int i = 0; i < arr.length; i++) {
				do {
					// 여기서 점수 입력받고
					System.out.print(arr[i] + "점수 입력 : ");
					score[k][i] = sc.nextInt();
					// 점수의 범위가 0보다 작거나 100보다 크면 다시 하란 소리
				} while (score[k][i] < 0 || score[k][i] > 100);
				// 안쪽 for 문 내부에 위치 -> 사람 한명 점수 합계
				
				score[k][score[k].length - 1] += score[k][i];
				avg[k] = (float) score[k][score[i].length - 1] / arr.length;
			}

			System.out.println("합계 : " + score[k][score[k].length - 1]);
			System.out.printf("평균 : %.2f\n", avg[k]);
		}
	}
}
