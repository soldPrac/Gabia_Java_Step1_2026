package chapter03.forTest;

import java.util.Scanner;

public class For09 {

	public static void main(String[] args) {		
		int quantity = 5;
		int pencilPrice = 500;		
		int notePrice = 1000;		
		int eraserPrice = 300;
		
		System.out.println("=== 연필 ===");
		for(int i = 0; i < quantity; i++) {
			System.out.println("연필 " + (i+1) + "개: " + pencilPrice * (i + 1));
		}
		System.out.println("");
		
		System.out.println("=== 노트 ===");
		for(int i = 0; i < quantity; i++) {
			System.out.println("노트 " + (i+1) + "개: " + notePrice * (i + 1));
		}
		System.out.println("");
		
		System.out.println("=== 지우개 ===");
		for(int i = 0; i < quantity; i++) {
			System.out.println("지우개 " + (i+1) + "개: " + eraserPrice * (i + 1));
		}
		System.out.println("");

	}

}
