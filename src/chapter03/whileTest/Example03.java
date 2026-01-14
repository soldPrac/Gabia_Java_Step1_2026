package chapter03.whileTest;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		boolean run = true;
		int balance = 0;
		int money;
		int number;
		
		Scanner scan = new Scanner(System.in);
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			//nextInt()로 받으면 정수만 number에 입력되고 엔터를 입력하는 순간 한줄이 버퍼에 담김
			// 이후에 scan.nextLine()을 사용하면 버퍼의 한줄을 가져와서 에러 발생
			number = Integer.parseInt(scan.nextLine());
			switch(number) {
			case 1:
				System.out.print("예금액> ");
				money = Integer.parseInt(scan.nextLine());
				if(money < 0) {
					System.out.println("음수를 입력할 수 없습니다.");
					break;
				}
				balance += money;
				break;
			case 2:
				System.out.print("출금액> ");
				money = Integer.parseInt(scan.nextLine());
				if(money < 0) {
					System.out.println("음수를 입력할수 없습니다.");
					break;
				}
				if(balance < money) {
					System.out.println("잔고가 부족합니다");
					break;
				}
				balance -= money;
				break;
			case 3:
				System.out.print("잔고> ");
				System.out.println(balance);
				break;
			case 4:
				run = false;
				System.out.println("프로그램 종료");
				break;
			default:
				System.out.println("잘못입력하셨습니다");
			}			
		}
	}
}
