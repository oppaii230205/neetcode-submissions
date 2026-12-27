class Solution {
    private boolean dfs(List<Integer>[] adj, int cur, int[] visited) {
        if (visited[cur] == 1) {
            return true;
        }

        if (visited[cur] == 0) {
            return false; // cycle detect
        }

        visited[cur] = 0; // start traversing

        for (int neighbor : adj[cur]) {
            if (!dfs(adj, neighbor, visited)) {
                return false;
            }
        }

        visited[cur] = 1; // finish traversing
        return true;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj = new ArrayList[numCourses];
        
        for (int i = 0; i < numCourses; ++i) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : prerequisites) {
            adj[edge[0]].add(edge[1]);
        }

        // Check
        // for (int i = 0; i < numCourses; ++i) {
        //     System.out.println(adj[i]);
        // }

        int[] visited = new int[numCourses]; // -1, 0, 1
        for (int i = 0; i < numCourses; ++i) {
            visited[i] = -1; 
        }
        
        for (int i = 0; i < numCourses; ++i) {
            if (!dfs(adj, i, visited)) {
                return false;
            }
        }

        return true;
    }
}