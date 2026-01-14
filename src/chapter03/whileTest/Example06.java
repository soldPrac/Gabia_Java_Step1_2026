package chapter03.whileTest;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		int cnt, num;
		boolean run = true;
		String str = ""; 
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=Integer.parseInt(scan.nextLine()); //1. 2. 3
			
			switch(num) {
			case 1:
				System.out.print("빵 개수 입력: ");
				cnt = Integer.parseInt(scan.nextLine());
				for(int i = 1; i <= cnt; i++) {
					System.out.printf("빵 %d개\n", i);
				}
				System.out.printf("빵 %d개가 완성 되었습니다.\n", cnt);
				break;
			case 2:
				System.out.print("빵 개수 입력: ");
				cnt = Integer.parseInt(scan.nextLine());
				System.out.print("빵 종류 선택: ");
				str = scan.nextLine();
				for(int i = 1; i <= cnt; i++) {
					System.out.printf("%s빵 %d개\n", str, i);
				}
				System.out.printf("요청하신 %d개의 %s빵이 완성되었습니다.\n", cnt, str);
				break;
			case 3:
				System.out.println("프로그램 종료");
				run = false;
				break;
			default:
				System.out.println("1,2,3중에 선택해주세요.");
			}
		}
	}

}
