class Solution {
    public boolean dfs(HashMap<String, List<String>> mp, String cur, List<String> res, int targetLen) {
        if (res.size() == targetLen) {
            return true;
        }

        if (!mp.containsKey(cur)) {
            return false;
        }

        List<String> temp = new ArrayList<>(mp.get(cur));
        for (String neighbor : temp) {
            res.add(neighbor);
            mp.get(cur).remove(neighbor);
            if (dfs(mp, neighbor, res, targetLen)) {
                return true;
            }
            res.remove(res.size() - 1);
            mp.get(cur).add(neighbor);
        }

        return false;
    }

    public List<String> findItinerary(List<List<String>> tickets) {
        tickets.sort((t1, t2) -> {
            if (!t1.get(0).equals(t2.get(0))) {
                return t1.get(0).compareTo(t2.get(0));
            }

            return t1.get(1).compareTo(t2.get(1));
        });

        // Test
        // System.out.println(tickets); // OK

        HashMap<String, List<String>> mp = new HashMap<>();
        for (List<String> ticket : tickets) {
            if (!mp.containsKey(ticket.get(0))) {
                mp.put(ticket.get(0), new ArrayList<>());
            }
            mp.get(ticket.get(0)).add(ticket.get(1));
        }

        // Test
        // System.out.println(mp); // OK

        List<String> res = new ArrayList<>();
        res.add("JFK");

        dfs(mp, "JFK", res, tickets.size() + 1);

        return res;
    }
}