package chapter02;

public class Example08 {

	public static void main(String[] args) {
		/*
		 * 1. 피자는 총 5판이 있고, 한 판당 8조각입니다.
		 * 2. 친구는 12명입니다.
		 * 3. 친구 한 명당 먹을 수 있는 피자 조각 수를 계산하세요.
		 * 4. 남는 피자 조각 수를 계산하세요.
		 * 5. 결과를 출력하세요.
		 */
		
		int pizza, slice, friends;
		
		pizza = 5;
		slice = 8;
		friends = 12;
		
		int slicePerFriends = (pizza*slice)/friends;
		int remainPizzaSlice = (pizza*slice)%friends;
		
		System.out.println("친구 한명당 먹을수 있는 피자 조각: " + slicePerFriends + "조각");
		System.out.println("남은 피자 조각: " + remainPizzaSlice + "조각");
		

	}

}
