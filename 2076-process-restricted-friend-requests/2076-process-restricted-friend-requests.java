class Solution {
    // Union-Find (DSU) Data Structure
    class DSU {
        int[] parent;

        public DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]); // Path compression
        }

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = dsu.find(u);
            int rootV = dsu.find(v);

            // If already in the same component, request succeeds
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            // Check if unioning rootU and rootV violates any restriction
            boolean canUnion = true;
            for (int[] res : restrictions) {
                int rootX = dsu.find(res[0]);
                int rootY = dsu.find(res[1]);

                // If connecting rootU and rootV makes rootX and rootY connected
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canUnion = false;
                    break;
                }
            }

            if (canUnion) {
                dsu.union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}