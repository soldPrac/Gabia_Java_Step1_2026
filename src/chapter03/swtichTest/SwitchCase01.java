package chapter03.swtichTest;

public class SwitchCase01 {

	public static void main(String[] args) {
		int ranking = 2;
		char medalColor;
		
		switch (ranking) {
		case 3:{
			medalColor = 'B';
			break;
		}		
		case 2:
			medalColor = 'S';
			break;
		case 1:
			medalColor = 'G';
			break;
		case 4:
			medalColor = 'A';
			break;
		default:
			medalColor = 'A';
		}
		System.out.println(ranking + "등 메달은" + medalColor + "입니다");
	}

}
