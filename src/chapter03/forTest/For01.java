package chapter03.forTest;

public class For01 {

	public static void main(String[] args) {
		// 1 ~ 10까지의 합
		
		int sum = 0;
		
		int i;
		System.out.println("1부터 10까지의 수 출력");
		for(i = 0; i<10;i++) {
			System.out.print(i + " ");
		}
		System.out.println();
		System.out.println("-------------------");
		int k;
		for(k = 0; k<10; ++k) {
			System.out.print((k+1) + " ");
		}
		
		System.out.println();
		System.out.println("-------------------");
		
		int j;
		int hap = 0;
		for(j = 0; j<10; j++) {
			hap += j;
			System.out.println("Current J: " + j + ", hap: " + hap);
		}
		System.out.println("1부터 10까지의 합: " + hap);
		
	}

}
