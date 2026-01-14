package chapter02;

public class LogicTest_11 {

	public static void main(String[] args) {
		int num1 = 10;
		int num2 = 20;
		
		System.out.println("----------AND----------");
		boolean flag1=(num1>10)&&(num2>20);
		System.out.println("false && false : "+ flag1);
		
		boolean flag2=(num1>10)&&(num2>0);
		System.out.println("false && true : "+ flag2);
		
		boolean flag3=(num1>1)&&(num2>20);
		System.out.println("true && false : "+ flag3);
		
		boolean flag4=(num1>0)&&(num2>0);
		System.out.println("true && true : "+ flag4);
		
		System.out.println("----------or----------");
		boolean orFlag1=(num1>10)||(num2>20);
		System.out.println("false || false : "+ orFlag1);
		
		boolean orFlag2=(num1>10)||(num2>0);
		System.out.println("false || true : "+ orFlag2);
		
		boolean orFlag3=(num1>1)||(num2>20);
		System.out.println("true || false : "+ orFlag3);
		
		boolean orFlag4=(num1>0)||(num2>0);
		System.out.println("true || true : "+ orFlag4);
		
		
		boolean flag9 = (num1 == num2);
		System.out.println(flag9);
		boolean flag10 = (num1 != num2);
		System.out.println(flag10);
		
		
	}

}
