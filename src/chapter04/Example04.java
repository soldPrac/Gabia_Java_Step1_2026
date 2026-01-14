package chapter04;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		// 학생수을 입력받아, 점수를 입력하고 점수리스트를 출력하고 총점과 평균을 분석하는 프로젝트
		
		boolean run = true;
		
		int studentNum = 0;
		int[] score = null;
		
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("-----------------------------------------------");
			System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
			System.out.println("-----------------------------------------------");
			System.out.print("선택> ");
			
			int selectNo = Integer.parseInt(scan.nextLine());
			
			switch (selectNo) {
			case 1:
				System.out.print("학생수를 입력하세요: ");
				studentNum = Integer.parseInt(scan.nextLine());
				score = new int[studentNum];
				break;
			case 2:
				for(int i = 0; i < score.length; i++) {
					System.out.printf("점수를 입력하세요([%d]번 학생): ",(i+1));
					score[i] = Integer.parseInt(scan.nextLine());
				}
				break;
			case 3:
				for(int i = 0; i < score.length; i++) {
					System.out.printf("%d번 학생의 점수: %d\n", (i+1), score[i]);
				}
				break;
			case 4:
				int max = 0;
				int sum = 0;
				double avg = 0.0;
				for(int i = 0; i < score.length; i++) {
					sum += score[i];
					max = max < score[i]?score[i]:max;
				}
				avg = (double)sum/score.length;
				System.out.printf("최댓값: %d\n총점: %d\n평균: %.1f\n", max, sum, avg);
				break;
			case 5:
				System.out.println("프로그램 종료");
				run = false;
				break;
			default:
				System.out.println("잘못된 번호입니다");	
			}
		}

	}

}
