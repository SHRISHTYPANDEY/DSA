
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create graphs for items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Dependency within the same group
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    // Dependency between different groups
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Topological sort of items
        List<Integer> sortedItems =
            topologicalSort(itemGraph, itemIndegree);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Store items according to their groups
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        // Build final answer using sorted group order
        List<Integer> result = new ArrayList<>();

        for (int g : sortedGroups) {
            result.addAll(groupedItems.get(g));
        }

        // Convert List to int[]
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}
