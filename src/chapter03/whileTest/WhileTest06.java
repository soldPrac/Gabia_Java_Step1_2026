package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num, cnt = 0, sum = 0;
		double avg;

		while (true) {
			System.out.print("숫자를 입력하세요(0을 입력하면 종료): ");
			num = scan.nextInt();
			if(num == 0) break;
			sum += num;
			cnt++;
		}
		avg = (double)sum / cnt;
		//입력된 숫자의 갯수, 총합, 평균
		System.out.printf("입력된 횟수: " + cnt + "\n입력된 숫자의 총합: " + sum + "\n입력된 숫자의 평균: %.3f", avg);
	}

}
