package chapter04;

public class ArrayTest_05 {

	public static void main(String[] args) {
		char[] alpha = new char[26];
		char ch = 'A';
		
		for(int i = 0; i < alpha.length; i++) {
			alpha[i] = (char)(ch+i);
		}
		
		for(int i = 0; i < alpha.length; i++) {
			System.out.printf("alpha[%d]: %c \n", i, alpha[i]);
		}

	}

}
