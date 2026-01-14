package chapter03.whileTest;

public class Example02 {

	public static void main(String[] args) {
		// 팩토리얼 알고리즘
		/*
		 * 5! -> 5x4x3x2x1 => n! -> n*(n-1)*(n-2)*(n-3)*(n-4)
		 */
		
		int num = 5;
		int factorial = 1;
		
		while(num > 0) {
			factorial *= num--;
		}
		System.out.println("Factorial: " + factorial);
	}

}
