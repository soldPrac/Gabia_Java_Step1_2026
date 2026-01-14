package chapter05;

import java.util.Arrays;

import javax.swing.JOptionPane;

public class MyLotto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = Integer.parseInt(JOptionPane.showInputDialog("원하는 로또 구매횟수를 입력하세요"));
		int cnt = 0;
		System.out.println("==== 이번주 로또 예상번호 ====");

		while (number > cnt) {
			System.out.print("[" + (cnt + 1) + "]: ");
			int[] lotto = new int[6];
			int index = 0;
			
			//로또 6개 출력
			while(index < 6) {
				int num = (int)(Math.random() * 45) + 1;
				//중복체크
				if(!contains(lotto, num)) {
					lotto[index++] = num;
				}
			}
			
			Arrays.sort(lotto);
			
			for(int num:lotto) {
				System.out.print(num + " ");
			}
			System.out.println();
			cnt++;
		}
	}
	
	public static boolean contains(int[] arr, int number) {
		for(int i : arr) {
			if(i == number) return true;
		}
		return false;
	}

}
