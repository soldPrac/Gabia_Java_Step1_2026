package chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {
		StudentInfo_06 student1 = new StudentInfo_06(1000, "재윤", 4, "송파구");
		
		System.out.println(student1.studentID);
		System.out.println(student1.grade);
		System.out.println(student1.address);
		System.out.println(student1.getStudentName());
		System.out.println();
		
		//기본생성자		
		StudentInfo_06 studentKim = new StudentInfo_06();
		studentKim.address = "강동구";
		studentKim.setStudentName("박동훈");
		System.out.println(studentKim.address);
		System.out.println(studentKim.getStudentName());
	}

}
