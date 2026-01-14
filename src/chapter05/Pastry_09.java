package chapter05;

import java.util.Scanner;

public class Pastry_09 {
	// 멤버 변수

	// 생성자
	public Pastry_09() {

	}

	// 메서드
	public void makeBread() {
		System.out.println("빵을 만듭니다.");
	}

	// Overload
	public void makeBread(int cnt) {
		for (int i = 0; i < cnt; i++) {
			System.out.println((i + 1) + "번째 빵을 만들었습니다.");
		}
		System.out.println("요청 하신 " + cnt + "개의 빵을 모두 만들었습니다");
	}

	// Overload
	public void makeBread(int cnt, String name) {
		for (int i = 0; i < cnt; i++) {
			System.out.println((i + 1) + "번째 " + name + "빵을 만들었습니다.");
		}
		System.out.println("요청 하신 " + cnt + "개의 " + name + "빵을 모두 만들었습니다");
	}
	
	//-----------------------
	
	void order() {
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int num, cnt;
		String str;
		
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
				makeBread(cnt);
				break;
			case 2:
				System.out.print("빵 개수 입력: ");
				cnt = Integer.parseInt(scan.nextLine());
				System.out.print("빵 종류 선택: ");
				str = scan.nextLine();
				makeBread(cnt, str);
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
