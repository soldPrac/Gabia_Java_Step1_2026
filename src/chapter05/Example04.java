package chapter05;

public class Example04 {
	
	public double calculateAverage(int[] arr) {
		double avg = 0.0;
		int sum = 0;
		for(int i:arr) {
			sum += i;
		}
		avg = (double)sum/arr.length;
		
		return avg;
	}

	public static void main(String[] args) {
		Example04 calculator = new Example04();

		int[] numbers = { 5, 10, 15, 20, 25 };
		double average = calculator.calculateAverage(numbers);
		System.out.println("배열의 평균: " + average);

	}

}
