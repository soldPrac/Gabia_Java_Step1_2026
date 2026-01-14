package chapter05;

public class PastryMain {

	public static void main(String[] args) {
		Pastry_09 bread = new Pastry_09();
		
		bread.makeBread();
		bread.makeBread(7);
		bread.makeBread(3, "단팥");
		
		bread.order();

	}

}
