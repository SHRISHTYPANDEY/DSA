
class Solution {

    int[] parent;
    int[] size;

    // Find the ultimate parent
    int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Merge two groups
    void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        // Union by size
        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } 
        else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        // Initially everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        // Process every request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriends = true;

            // Already in the same group
            if (rootU != rootV) {

                // Check all restrictions
                for (int[] restriction : restrictions) {

                    int x = restriction[0];
                    int y = restriction[1];

                    int rootX = find(x);
                    int rootY = find(y);

                    // Will merging violate a restriction?
                    if ((rootU == rootX && rootV == rootY) ||
                        (rootU == rootY && rootV == rootX)) {

                        canBeFriends = false;
                        break;
                    }
                }
            }

            // Accept or reject request
            if (canBeFriends) {

                union(rootU, rootV);
                result[i] = true;

            } else {

                result[i] = false;
            }
        }

        return result;
    }
}
