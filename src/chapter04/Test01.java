package chapter04;

import java.util.LinkedList;
import java.util.Queue;

public class Test01 {

	public static void main(String[] args) {
		int a = solution("3 + 4 - 9 - 10 + 3");
		System.out.println(a);

	}

	public static int solution(String my_string) {
        int answer = 0;
        Queue<String> signQueue = new LinkedList<String>();
        Queue<Integer> numQueue = new LinkedList<Integer>();
        
        String temp = "";
        for(int i = 0; i < my_string.length(); i++){
        	char c = my_string.charAt(i);
            
            if(c != ' ') {
            	temp += Character.toString(c);
            }
            else {
            	numQueue.offer(Integer.parseInt(temp));
            	char sign = my_string.charAt(++i);
            	i++;
            	signQueue.offer(Character.toString(sign));
            	temp = "";
            }
        }

        numQueue.offer(Integer.parseInt(temp));
        answer = numQueue.poll();
        while(!signQueue.isEmpty()){
            String sign = signQueue.poll();
            int n = numQueue.poll();
            if(sign.equals("+")) {
                answer += n;
            }
            else{
                answer -= n;
            }
        }
        return answer;
	}
}
