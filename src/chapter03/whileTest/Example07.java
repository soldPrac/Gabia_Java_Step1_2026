package chapter03.whileTest;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu = "";
		int totalPrice;
		
		while(run) {
			System.out.println("스마트 카페 주문 시스템");
			System.out.println("1. 커피 주문 | 2. 디저트 주문 | 3. 영수증 출력 | 4. 종료");
			System.out.println("==============================================");
			System.out.print("선택>> ");
			choice = Integer.parseInt(scan.nextLine());
			totalPrice = 0;
			switch (choice) {
			case 1:
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());
				System.out.print("온도 선택 (1.HOT / 2.ICE): ");
				temperature = Integer.parseInt(scan.nextLine());
				System.out.print("사이즈 (1.Regular / 2.Large): ");
				size = Integer.parseInt(scan.nextLine());
				int price = 0;
				String sizeStr = "";
				String tempStr = "";
				if(temperature == 1) {
					tempStr = "HOT";
					price = 4000;
				}
				else if(temperature == 2) {
					tempStr = "ICE";
					price = 4500;
				}
				else {
					System.out.println("잘못된 값입니다.");
					break;
				}
				
				if(size == 1) {
					sizeStr = "Regular";
				}
				else if(size == 2) {
					sizeStr = "Large";
					price += 500;
				}
				else {
					System.out.println("잘못된 값입니다.");
					break;
				}
				menu = "아메리카노";
				
				System.out.println("=== 커피 주문 내역 ===");
				for(int i = 1; i <= count; i++) {
					System.out.printf("%s %s (%s) - %d원\n", tempStr, menu, sizeStr, price);	
					totalPrice += price;
				}
				System.out.println("총 금액: " + totalPrice);
				
				break;
			case 2:
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());
				System.out.print("디저트 종류 (케이크/쿠키/마카롱): ");
				menu = scan.nextLine();
				
				price = 0;
				if(menu.equals("케이크")) {
					price = 5000;
				}
				else if(menu.equals("쿠키")) {
					price = 1000;
				}
				else if(menu.equals("마카롱")) {
					price = 2500;
				}
				else {
					System.out.println("잘못된 값입니다");
					break;
				}
				
				System.out.println("=== 디저트 주문 내역 ===");
				for(int i = 1; i <= count; i++) {
					System.out.printf("%d. %s = %d원\n", i, menu, price);	
					totalPrice += price;
				}
				if(count >= 3) {
					int discount = (int)(totalPrice * 0.1);
					System.out.printf(" 3개 이상 구매 할인! - %d원\n", discount);
					totalPrice -= discount;
				}
				System.out.println("총 금액: " + totalPrice + "원");
				break;
			case 3:
				System.out.println("\n╔═══════════════════════════════════════╗");
                System.out.println("║            📜 영 수 증 📜               ║");
                System.out.println("╠═══════════════════════════════════════╣");
                System.out.println("║  스마트 카페에서 구매해주셔서                 ║");
                System.out.println("║  감사합니다!                             ║");
                System.out.println("╚═══════════════════════════════════════╝\n");
				break;
			case 4:
				run = false;
				break;
			default:
			}
		}

	}

}
