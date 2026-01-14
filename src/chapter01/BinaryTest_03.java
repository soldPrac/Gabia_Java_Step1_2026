package chapter01;

public class BinaryTest_03 {

	public static void main(String[] args) {
		/*
//		byte -> 1byte 2의 8승(-128 ~127)
//		아주 작은 숫자만 사용
		
//		short -> 2byte 2의 16승(~32,768 ~32,767)
///		int -> 4byte 42억(가장 많이 사용)
///		long -> 8byte 18경(7800000L)
	*/
		byte myByte=100;
		short myShort=20000;
		int myInt=1000000000;
		long myLong=900000000000000L;
		
		System.out.println("byte: " + myByte);
		System.out.println("short: " + myShort);
		System.out.println("int: " + myInt);
		System.out.println("long: " + myLong);
		
		int result = myByte+myShort;
		
		//타입확인
		System.out.println(
			    ((Object)(result)).getClass().getName()
			    );
		System.out.println("result: " + result);
		System.out.println("result: " + (myByte + myShort));
	}

}
