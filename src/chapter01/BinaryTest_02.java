package chapter01;

public class BinaryTest_02 {

	public static void main(String[] args) {
		int num = 10;
		int bNum = 0B1000;
		int oNum = 010;
		
		System.out.println("10진수: " + num);
		System.out.println("8진수: " + oNum);
		System.out.println("2진수: " + bNum);
		System.out.println("---------------------------------");
		
		int bNum2 = 0B10000 ; //16
		int hNum = 0x10; //16진수(0x)의 16
		
		System.out.println("2진수: " + bNum2);
		System.out.println("16진수: " + hNum);
	}
}
