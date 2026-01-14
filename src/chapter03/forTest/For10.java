package chapter03.forTest;

public class For10 {

	public static void main(String[] args) {
		int jobCnt = 3;
		int level = 4;
		String job = "";
		int increaseGold = 0;
		int totalGold = 0;
		
		for(int i = 0; i < jobCnt; i++) {
			switch (i) {
				case 0:
					job = "전사";
					increaseGold = 1000;
					break;
				case 1:
					job = "마법사";
					increaseGold = 1500;
					break;
				case 2:
					job = "궁수";
					increaseGold = 1200;
					break;
			}
			System.out.println("=== " + job + " ===");
			for(int j = 1; j <= level; j++) {
				totalGold += increaseGold*j;
				System.out.println("레벨 " + j + " -> " + (j+1) + (": ") + (increaseGold*j) + 
						"골드, 누적: " + totalGold + "골드");
			}
			System.out.println(job + " 총 획득 골드: " + totalGold + "골드\n");
			totalGold = 0;
		}
		
		System.out.println("게임 끝! 모음을 즐기세요!");

	}

}
