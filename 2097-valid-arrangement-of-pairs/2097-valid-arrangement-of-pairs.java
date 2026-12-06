import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Find Eulerian path start: node with outDegree - inDegree == 1
        int start = pairs[0][0];
        for (int node : outDegree.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // Iterative Hierholzer's algorithm to avoid deep recursion stack overflow
        List<int[]> result = new ArrayList<>(pairs.length);
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> edgeStartStack = new ArrayDeque<>();
        nodeStack.push(start);

        while (!nodeStack.isEmpty()) {
            int curr = nodeStack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.removeFirst();
                nodeStack.push(next);
                edgeStartStack.push(curr);
            } else {
                nodeStack.pop();
                if (!edgeStartStack.isEmpty()) {
                    int prev = edgeStartStack.pop();
                    result.add(new int[]{prev, curr});
                }
            }
        }

        Collections.reverse(result);
        return result.toArray(new int[0][]);
    }
}