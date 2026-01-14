package chapter05;

public class Example03 {
	public static int findMax(int[] arr) {
		int max = 0;
		
		for(int i = 0; i < arr.length; i++) {
			if(max < arr[i]) {
				max = arr[i];
			}
		}
		
		return max;
	}
	public static void main(String[] args) {
		int[] numbers = {3,6,4,3,2,4,8,9,10,1,0};
		
		int maxNum = findMax(numbers);
		
		System.out.println("최대값: " + maxNum);

	}

}
