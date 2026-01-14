package chapter06;

public class TakeTrans_08 {

	public static void main(String[] args) {
		//학생 2명 생성 
		StdInfo studentJames = new StdInfo("James", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);
		
		Bus bus100 = new Bus(100);
		
		studentJames.takeBus(bus100); //studentJames가 bus100번 버스 타기
		studentJames.showInfo(); //학생 잔액 확인
		bus100.showinfo(); //버스수입
		
		System.out.println();
		
		Bus bus999 = new Bus(999);
		studentTom.takeBus(bus999); //studentTom이 bus999번 버스 타기
		studentTom.showInfo(); //학생잔액 확인
		bus999.showinfo(); //버스 수입
		
		System.out.println("-----------------------");
		
		Subway line2 = new Subway("2");
		studentJames.takeSubway(line2);
		studentJames.showInfo();
		line2.showinfo();
		studentTom.takeSubway(line2);		
		studentTom.showInfo();
		line2.showinfo();
		
		System.out.println();
		
		Subway line3 = new Subway("3");
		studentTom.takeSubway(line3);
		studentTom.showInfo();
		line3.showinfo();
	}

}
