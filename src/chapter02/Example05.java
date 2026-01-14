package chapter02;

import java.util.Scanner;

public class Example05 {

	public static void main(String[] args) {
		/*
		 * Scanner 을 사용하여 두 개의 불리언(boolean) 변수 isSunny와 isWarm을 입력받아,
		 * 날씨가 화창하면서 따뜻한지 여부를
		 * 출력하는 프로그램을 작성하세요. 
		 * (날씨가 화창하면서 따뜻한지에 대한 변수 isNiceWeather 으로 작성하세요.)
		 */
		
		Scanner sc = new Scanner(System.in);
		boolean isSunny, isWarm, isNiceWeather;
		
		System.out.print("닐씨가 화창한가요? (true/false): ");
		isSunny = sc.nextBoolean();
		System.out.print("닐씨가 따뜻한가요? (true/false): ");
		isWarm = sc.nextBoolean();
		
		isNiceWeather = (isSunny && isWarm);
		
		String result;
		
		result = isNiceWeather?"오늘은 날씨가 좋습니다.":"오늘은 날씨가 별로네요";
		
		System.out.println(result);
	}

}
