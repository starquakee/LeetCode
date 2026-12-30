import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class num2053 {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map=new HashMap<>();
        int num=0;
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1)num++;
            if(num==k)return arr[i];
        }

        return "";
    }
}
