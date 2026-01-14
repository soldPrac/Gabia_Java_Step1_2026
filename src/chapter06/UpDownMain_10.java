package chapter06;

import java.util.Random;
import java.util.Scanner;

public class UpDownMain_10 {

	public static void main(String[] args) {
		int select;
		String check;
		Random ran = new Random();

		int target = ran.nextInt(50) + 1;
		// 객체생성 
		UpDown updown = new UpDown(target);

		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.print("숫자를 입력하세요(1~50): ");
			select = Integer.parseInt(scan.nextLine());
			if(updown.check(select)) break;
		}

	}

}
