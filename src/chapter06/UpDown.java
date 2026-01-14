package chapter06;

public class UpDown {

	private int targetNum;
	private int count;
	
	public UpDown(){
		count = 0;
	}
	
	
	
	public UpDown(int targetNum) {
		this.targetNum = targetNum;
		count = 0;
	}



	public boolean check(int num) {
		count++;
		if(targetNum > num) {
			System.out.println("UP");
			return false;
		}
		else if(targetNum < num) {
			System.out.println("DOWN");
			return false;
		}
		else {
			System.out.println(count + "회만에 정답!");
			return true;
		}
	}
}
