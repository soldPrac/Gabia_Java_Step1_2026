package chapter03.forTest;

public class test01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String testCase = "onetwothreefourfivesixseveneightnine";
		long answer = solution(testCase);
		
		System.out.println(answer);
	}
	
	public static long solution(String numbers) {
        long answer = 0;
        String tempStr = "";
        String tempStr2 = "";
        
        for(int i = 0; i < numbers.length(); i++){
            tempStr += numbers.charAt(i);
            System.out.println(tempStr);
            
            switch(tempStr){
                case "zero":
                    tempStr2 += "0";
                    tempStr = "";
                    break;
                case "one":
                    tempStr2 += "1";
                    tempStr = "";
                    break;
                case "two":
                    tempStr2 += "2";
                    tempStr = "";
                    break;
                case "three":
                    tempStr2 += "3";
                    tempStr = "";
                    break;
                case "four":
                    tempStr2 += "4";
                    tempStr = "";
                    break;
                case "five":
                    tempStr2 += "5";
                    tempStr = "";
                    break;
                case "six":
                    tempStr2 += "6";
                    tempStr = "";
                    break;
                case "seven":
                    tempStr2 += "7";
                    tempStr = "";
                    break;
                case "eight":
                    tempStr2 += "8";
                    tempStr = "";
                    break;
                case "nine":
                    tempStr2 += "9";
                    tempStr = "";
                    break;                    
            }
            System.out.println(tempStr2);
            
        }
        answer = Long.parseLong(tempStr2);
        System.out.println("final: " + tempStr2);
        return answer;
	}
}
