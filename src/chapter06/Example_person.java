package chapter06;

public class Example_person {
	public String name;
	public double height;
	public double weight;
	
	public Example_person() {
		
	}
	
	public Example_person(String name) {
		this.name = name;
	}

	public Example_person(String name, double height, double weight) {
		this.name = name;
		this.height = height;
		this.weight = weight;
	}
}
