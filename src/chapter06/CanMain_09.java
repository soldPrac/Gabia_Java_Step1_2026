package chapter06;

import java.util.Scanner;

public class CanMain_09 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int money;
		
		Vending ven = new Vending();
		ven.init();
		System.out.print("돈을 넣어주세요: ");
		money = Integer.parseInt(scan.nextLine());
		ven.showCans(money);
		System.out.println("=========================");
		System.out.print("음료를 선택하세요: ");
		String name = scan.nextLine();
		ven.outCan(name);

	}

}
