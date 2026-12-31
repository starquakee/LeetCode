import java.util.HashSet;
import java.util.Set;

public class num1791 {
    public int findCenter(int[][] edges) {
        Set<Integer> set = new HashSet<>();
        set.add(edges[0][0]);
        set.add(edges[0][1]);
        if(set.contains(edges[1][0]))return edges[1][0];
        return edges[1][1];
    }
}
