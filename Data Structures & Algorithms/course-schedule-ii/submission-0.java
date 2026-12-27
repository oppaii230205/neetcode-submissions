class Solution {
    private boolean dfs(int cur, ArrayList<ArrayList<Integer>> list,  ArrayList<Integer> output, ArrayList<Integer> states) {
        if (states.get(cur) == 1) { // visited
            return true;
        }

        if (states.get(cur) == 0) { // visiting -> cycle!
            return false;
        }

        states.set(cur, 0); // visiting
        for (int neighbor : list.get(cur)) {
            if (!dfs(neighbor, list, output, states)) {
                return false;
            }
        }

        states.set(cur, 1); // visited
        output.add(cur);
        return true;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = numCourses;

        ArrayList<ArrayList<Integer>> list = new ArrayList<>(n); // adjacency list
        for (int i = 0; i < n; ++i) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; ++i) {
            int course = prerequisites[i][0];
            int prereq = prerequisites[i][1];

            list.get(course).add(prereq);
        }

        /*
        There're 3 states:
        - visited: already in the output, do not need to re-visit (1)
        - visiting: not in the output yet, but in the cycle (detect cycle) (0)
        - unvisited: in neither output nor cycle (-1)
        */
        ArrayList<Integer> states = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) {
            states.add(-1);
        }

        ArrayList<Integer> output = new ArrayList<>();

        for (int i = 0; i < n; ++i) {
            if (!dfs(i, list, output, states)) {
                return new int[0];
            }
        }

        return output.stream().mapToInt(i -> i).toArray();
    }
}