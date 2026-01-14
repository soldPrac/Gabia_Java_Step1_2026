package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.print("Java 교과목 점수를 입력하세요: ");
			int score = scan.nextInt();
			
			if(score < 0 || score > 100) {
				System.out.println("잘못된 범위입니다.");
			}
			else {
				if(score >= 60) {
					System.out.println("합격입니다.");
				}
				else {
					System.out.println("불합격입니다.");
				}
				break;
			}
		}
		
		System.out.println("프로그램 종료");

	}

}
