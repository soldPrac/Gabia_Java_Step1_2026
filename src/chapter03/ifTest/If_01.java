package chapter03.ifTest;

public class If_01 {

	public static void main(String[] args) {
		
		//#1 if
		int age = 5;
		
		if(age >= 8) {
			System.out.println("학교에 다닙니다.");
		}
		System.out.println("학교에 다니지 않습니다.");
		System.out.println("-----------------------");
		
		//#2 if
		int age2 = 10;
		
		if(age2 >= 8) {
			System.out.println("학교에 다닙니다.");
		}
		else {
			System.out.println("학교에 다니지 않습니다.");
		}
		
		System.out.println("-----------------------");

	}

}
