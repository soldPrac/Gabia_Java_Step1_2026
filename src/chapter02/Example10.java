package chapter02;

import java.util.Scanner;

public class Example10 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 용돈 금액을 입력받으세요.
		 * 2. 용돈을 3명에게 똑같이 나눠줍니다.
		 * 3. 한 명당 받는 금액을 계산하세요.
		 * 4. 나머지 금액을 계산하세요.
		 * 5. 나머지 금액이 있으면 "나머지 ○원은 저금하세요!", 
		 *    없으면 "딱 떨어집니다!"를 출력하세요.
		 * 6. 삼항연산자를 사용하세요.
		 */
		Scanner sc = new Scanner(System.in);
		System.out.print("용돈을 입력하세요: ");
		int money = sc.nextInt();
		int people = 3;
		int moneyPerPerson = money/people;
		int remainder = money%people;
		String result = remainder != 0?"나머지 " + remainder + "원은 저금하세요!":"딱 떨어집니다!";
		
		System.out.println(result);

	}

}
