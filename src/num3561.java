import java.util.ArrayDeque;

public class num3561 {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        ArrayDeque<Character> stack= new ArrayDeque<>();
        stack.push(s.charAt(0));
        for(int i=1;i<n;i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
                continue;
            }
            if(Math.abs(s.charAt(i)-stack.peek())==1||(s.charAt(i)=='a'&&stack.peek()=='z')||(s.charAt(i)=='z'&&stack.peek()=='a')){
                stack.pop();
            }else stack.push(s.charAt(i));
        }
        while (!stack.isEmpty()){
            sb.insert(0,stack.pop());
        }
        return sb.toString();
    }
}
