class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        int n = rooms.size();
        bfs(0, rooms, visited);
        for (int i = 0; i < n; i++) {
            if (!visited[i])
                return false;
        }
        return true;
    }

    private void bfs(int i, List<List<Integer>> rooms, boolean[] visited) {
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        visited[i] = true;
        int n = rooms.size();
        while (q.size() > 0) {
            int front = q.remove();
            for (int j = 0; j < rooms.get(front).size(); j++) {
                int x = rooms.get(front).get(j);
                if (!visited[x]) {
                    visited[x] = true;
                    q.add(x);
                }
            }
        }
    }
}