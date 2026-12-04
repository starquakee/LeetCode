public class num3884 {
    public int firstMatchingIndex(String s) {
        for(int i=0;i<s.length()/2+1;i++){
            if(s.charAt(i)==s.charAt(s.length()-1-i))return i;
        }
        return -1;
    }
}
