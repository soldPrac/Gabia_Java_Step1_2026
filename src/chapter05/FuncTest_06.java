package chapter05;

import java.util.Scanner;

public class FuncTest_06 {
	
	public static String EduStep(int edu) { //가 매개변수
		String step = "";
		
		switch (edu) {
		case 1:
			step = "초급";
			break;
		case 2:
			step = "중급";
			break;
		case 3:
			step = "고급";
			break;
		case 4:
			step = "특급";
			break;
		default:
			System.out.println("잘못입력하셨습니다.");
				
		}
		
		return step;
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("현재 수업 단게를 입력하세요: ");
		int currentStep = Integer.parseInt(scan.nextLine());
		String step = EduStep(currentStep); //실제 값이 들어 있는 매개변수 (실 매개변수)
		System.out.println("현재 수업 단계는 " + step + "단계입니다.");
	}

}
