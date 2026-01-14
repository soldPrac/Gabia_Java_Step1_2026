package chapter02;

import java.util.Scanner;

public class Example13 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 나이와 인원수를 입력받으세요.
		 * 2. 기본 입장료는 1인당 20,000원입니다.
		 * 3. 나이에 따른 할인율을 적용하세요.
		 *    - 7세 미만: 무료 (0원)
		 *    - 13세 미만: 50% 할인
		 *    - 65세 이상: 30% 할인
		 *    - 그 외: 정상가
		 * 4. 총 입장료를 계산하세요.
		 * 5. 5명 이상이면 단체 할인 10%를 추가로 적용하세요.
		 * 6. 삼항연산자를 활용하여 할인 적용 여부를 출력하세요.
		 */
		Scanner sc = new Scanner(System.in);
		long basePrice = 20000;
		long age, people, price;
		
		System.out.print("나이를 입력하세요: ");
		age = sc.nextLong();
		System.out.print("입장인원을 입력하세요: ");
		people = sc.nextLong();
		
		price = age < 7?0:age < 13?basePrice/2:age >= 65?(basePrice*70)/100:basePrice;
		price*=people;
		price = people>=5?(price*90)/100:price;
		
		String isDiscount = age < 7?"7세미만 무료 입장입니다.":
			age < 13?"13세미만 50% 할인입니다.":age >= 65?"65세이상 30% 할인입니다.":"정상가 입장입니다";
			
		String isGroupDiscount = people >= 5?"단체할인 대상입니다.":"단체할인 대상이 아닙니다.";
		
		System.out.println(isDiscount);
		System.out.println(isGroupDiscount);
		
		System.out.println("총입장료: " + price);

	}

}
