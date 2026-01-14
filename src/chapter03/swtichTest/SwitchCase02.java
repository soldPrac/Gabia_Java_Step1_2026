package chapter03.swtichTest;

import javax.swing.JOptionPane;

public class SwitchCase02 {

	public static void main(String[] args) {
		int num;
		num = Integer.parseInt(JOptionPane.showInputDialog("1~4사이의 번호를 입력하세요"));
		
		switch(num) {
		case 1:
			System.out.println("1번");
			System.out.println("예금조회를 선택하셨습니다.");
			break;
		case 2:
			System.out.println("2번");
			System.out.println("출금을 선택하셨습니다.");
			break;
		case 3:
			System.out.println("3번");
			System.out.println("입금을 선택하셨습니다.");
			break;
		case 4:
			System.out.println("4번");
			System.out.println("송금을 선택하셨습니다.");
			break;
		default:
			System.out.println("잘못된 번호 입니다");
		}

	}

}
