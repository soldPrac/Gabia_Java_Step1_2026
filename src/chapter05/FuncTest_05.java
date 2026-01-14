package chapter05;

import java.util.Scanner;

public class FuncTest_05 {

	public static void EduStep(int step) {
		if(step == 1) {
			System.out.println("해당 스터디 단계는 step1 입니다.");
		}
		else if(step == 2) {
			System.out.println("해당 스터디 단계는 step2 입니다.");
		}
		else if(step == 3) {
			System.out.println("해당 스터디 단계는 step3 입니다.");
		}
		else {
			System.out.println("해당 스터디 단계는 step4 입니다.");
		}
	}
	
	//-------------------------------------------
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("step >> ");
		int number = Integer.parseInt(scan.nextLine());
		
		EduStep(number);

	}

}
