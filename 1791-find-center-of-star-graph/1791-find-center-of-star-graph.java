class Solution {
    public int findCenter(int[][] edges) {
        // Center node har edge mein present hota hai, 
        // isliye sirf pehle 2 edges compare karna kaafi hai.
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];
    }
}