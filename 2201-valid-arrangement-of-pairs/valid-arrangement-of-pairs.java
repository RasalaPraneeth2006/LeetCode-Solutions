class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        int cap = n * 2;
        Map<Integer, Deque<Integer>> adj = new HashMap<>(cap);
        Map<Integer, Integer> netDeg = new HashMap<>(cap);

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            netDeg.put(u, netDeg.getOrDefault(u, 0) + 1);
            netDeg.put(v, netDeg.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netDeg.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] ans = new int[n][2];
        int writeIdx = n - 1;

        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> prevStack = new ArrayDeque<>();
        nodeStack.push(start);
        prevStack.push(-1);

        while (!nodeStack.isEmpty()) {
            int curr = nodeStack.peek();
            Deque<Integer> neighbors = adj.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pollFirst();
                nodeStack.push(next);
                prevStack.push(curr);
            } else {
                nodeStack.pop();
                int prev = prevStack.pop();
                if (prev != -1) {
                    ans[writeIdx--] = new int[]{prev, curr};
                }
            }
        }

        return ans;
    }
}