
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate in/out degree
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        List<Integer> path = new ArrayList<>();
        dfs(start, adj, path);

        // Reverse path
        Collections.reverse(path);

        // Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node,
                     Map<Integer, Stack<Integer>> adj,
                     List<Integer> path) {

        Stack<Integer> neighbors = adj.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pop();
            dfs(next, adj, path);
        }

        path.add(node);
    }
}
