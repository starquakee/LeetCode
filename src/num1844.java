public class num1844 {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==1) sb.append((char) (s.charAt(i-1)+s.charAt(i)-'0'));
            else sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
