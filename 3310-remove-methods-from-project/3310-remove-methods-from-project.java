import java.util.*;

class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<Integer>[] graph = new ArrayList[n];
        Arrays.setAll(graph, i -> new ArrayList<>());

        for (int[] inv : invocations) {
            graph[inv[0]].add(inv[1]); // u -> v (u invokes v)
        }

        // Step 1: BFS/DFS se k se reachable saare suspicious methods mark karo
        boolean[] suspicious = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(k);
        suspicious[k] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : graph[u]) {
                if (!suspicious[v]) {
                    suspicious[v] = true;
                    queue.offer(v);
                }
            }
        }

        // Step 2: Check karo kya koi non-suspicious method kisi suspicious method ko call karta hai
        for (int u = 0; u < n; u++) {
            if (suspicious[u]) continue;
            for (int v : graph[u]) {
                if (suspicious[v]) {
                    // Removal possible nahi hai -> saare methods return karo
                    List<Integer> all = new ArrayList<>(n);
                    for (int i = 0; i < n; i++) all.add(i);
                    return all;
                }
            }
        }

        // Step 3: Safe hai -> non-suspicious methods return karo
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!suspicious[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}