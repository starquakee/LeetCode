import java.util.*;

public class num2097 {
    public int[][] validArrangement(int[][] pairs) {
        // 存储图
        Map<Integer, List<Integer>> edges = new HashMap<>();
        // 存储入度和出度
        Map<Integer, Integer> indeg = new HashMap<>();
        Map<Integer, Integer> outdeg = new HashMap<>();

        for (int[] p : pairs) {
            int x = p[0], y = p[1];
            edges.computeIfAbsent(x, k -> new ArrayList<>()).add(y);
            indeg.merge(y, 1, Integer::sum);
            outdeg.merge(x, 1, Integer::sum);
        }

        // 寻找起始节点
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outdeg.entrySet()) {
            int x = entry.getKey();
            int occ = entry.getValue();
            // 如果有节点出度比入度恰好多 1，那么只有它才能是起始节点
            if (occ == indeg.getOrDefault(x, 0) + 1) {
                start = x;
                break;
            }
        }

        List<int[]> ans = new ArrayList<>();

        // 深度优先搜索（Hierholzer 算法）求解欧拉通路
        dfs(start, edges, ans);

        Collections.reverse(ans);
        return ans.toArray(new int[0][]);
    }

    private void dfs(int u, Map<Integer, List<Integer>> edges, List<int[]> ans) {
        List<Integer> neighbors = edges.getOrDefault(u, new ArrayList<>());
        while (!neighbors.isEmpty()) {
            int v = neighbors.remove(neighbors.size() - 1);
            dfs(v, edges, ans);
            ans.add(new int[]{u, v});
        }
    }
}
