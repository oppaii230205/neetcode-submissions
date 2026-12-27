class Solution {
    public boolean dfs(List<Set<Character>> adj, int[] visited, StringBuilder res, int cur) {
        if (visited[cur] == 0) {
            return false; // cycle detected!
        }

        else if (visited[cur] == 1) {
            return true; // already visited
        }

        visited[cur] = 0;
        for (Character neighbour : adj.get(cur)) {
            if (!dfs(adj, visited, res, neighbour - 'a')) {
                return false;
            }
        }

        visited[cur] = 1;
        res.append((char)(cur + 'a'));
        return true;
    }

    public String foreignDictionary(String[] words) {
        // ensure contains all appeared characters 
        // only need this in the last loop to only iterate through appeared character
        boolean[] appeared = new boolean[26];
        for (String word : words) {
            for (int i = 0; i < word.length(); ++i) {
                appeared[word.charAt(i) - 'a'] = true;
            }
        }

        // 'a' -> 0, 'b' -> 1, ..., 'z' -> 25
        List<Set<Character>> adj = new ArrayList<>(26);

        for (int i = 0; i < 26; ++i) {
            adj.add(new TreeSet<>());
        }

        for (int i = 0; i < words.length - 1; ++i) {
            int minLen = Math.min(words[i].length(), words[i + 1].length());

            // special case
            if (words[i].length() > words[i + 1].length() && words[i].contains(words[i + 1])) {
                return "";
            }

            for (int j = 0; j < minLen; ++j) {
                if (words[i].charAt(j) != words[i + 1].charAt(j)) {
                    adj.get(words[i].charAt(j) - 'a').add(words[i + 1].charAt(j));
                    break;
                }
            }
        }

        // Test
        // for (int i = 0; i < 26; ++i) {
        //     if (!adj.get(i).isEmpty()) {
        //         System.out.println((char)(i + 'a') + ": " + adj.get(i));
        //     }
        // }

        // Topological sort
        // 3 states: -1 (unvisited), 0 (visiting), 1 (visited)
        int[] visited = new int[26];
        for (int i = 0; i < 26 ; ++i) {
            visited[i] = -1;
        }

        StringBuilder res = new StringBuilder();

        for (int i = 0; i < 26; ++i) {
            if (appeared[i]) {
                if (!dfs(adj, visited, res,  i)) {
                    return "";
                }
            }
        }

        return res.reverse().toString();
    }
}
