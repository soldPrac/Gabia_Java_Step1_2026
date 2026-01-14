package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		Student_07 student1 = new Student_07();
		
		student1.studentName = "임성준";
		student1.address = "송파구";
		student1.showStudentInfo();
		
		Student_07 student2 = new Student_07("박재윤", "강동구"); 
		student2.showStudentInfo();
		
		Student_07 student3 = new Student_07();
		
		student3.setStudentName("강봄");
		student3.setAddress("강남구");
		student3.showStudentInfo();
		
		String name = student3.getStudentName();
		String address = student3.getAddress();
		System.out.println("이름: " + name + " 주소: " + address);
		
	}

}
