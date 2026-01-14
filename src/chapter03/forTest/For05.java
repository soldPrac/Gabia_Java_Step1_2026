package chapter03.forTest;

import java.util.Scanner;

public class For05 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int i;
		System.out.print("0보다 크면서 11보다 작은 숫자를 입력하세요: ");
		int a = scan.nextInt();

		if (a > 0 && a < 11) {
			for (i = 0; i < a; i++) {
				System.out.println("메리크리스마스");
			}
		} else {
			System.out.println("입력값이 잘못되었습니다.");
		}
		System.out.println("프로그램 종료");
	}

}
