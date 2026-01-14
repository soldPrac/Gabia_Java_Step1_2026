package chapter02;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		// 두 개의 숫자를 입력 받아서 첫 번째(num1) 숫자가 두 번째(num2) 숫자보다
		// 큰지 여부를 출력하는 프로그램을 작성하세요.
		Scanner sc = new Scanner(System.in);
		int num1, num2;
		
		System.out.print("첫번째 정수를 입력하시오: ");
		num1 = sc.nextInt();
		System.out.print("두번째 정수를 입력하시오: ");
		num2 = sc.nextInt();
		
		String result = num1 > num2?"첫번째 숫자가 두번째 숫자보다 큽니다"
				:num1 < num2?"두번째 숫자가 첫번째 숫자보다 큽니다":"두 숫자는 같습니다";
		System.out.println(result);

	}

}
