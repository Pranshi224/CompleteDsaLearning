import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];

        List<Set<Integer>> groupAdj = new ArrayList<>(groupCount);
        for (int i = 0; i < groupCount; i++) {
            groupAdj.add(new HashSet<>());
        }
        int[] groupIndegree = new int[groupCount];

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemIndegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupAdj.get(prevGroup).add(currGroup)) {
                    groupIndegree[currGroup]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree, groupCount);
        if (groupOrder.size() != groupCount) {
            return new int[0];
        }

        List<List<Integer>> itemListAdj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemListAdj.add(itemAdj.get(i));
        }
        List<Integer> itemOrder = topoSortFromLists(itemListAdj, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int gid : groupOrder) {
            List<Integer> itemsInGroup = groupedItems.get(gid);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Set<Integer>> adj, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }

    private List<Integer> topoSortFromLists(List<List<Integer>> adj, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}