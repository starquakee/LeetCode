import java.util.*;

public class num3842 {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();
        for(int bulb:bulbs){
            if(set.contains(bulb)){
                set.remove(bulb);
            }else set.add(bulb);
        }
        List<Integer> ans= new ArrayList<>();
        for(int c:set){
            ans.add(c);
        }
        Collections.sort(ans);
        return ans;
    }
}
