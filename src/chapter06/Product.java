package chapter06;

public class Product {
	public String name;
	public int price;
	public double discountRate;
	
	public Product() {

	}
	
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	public Product(String name, int price, double discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	public void showInfo() {
		System.out.printf("상품명: %s 원가: %d 할인율: %.2f%% 할인된 가격: %d\n", name, price, discountRate*100, getDiscountPrice());
	}
	
	public int getDiscountPrice() {
		return price - (int)(price * discountRate);
	}

}
