class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            graph.computeIfAbsent(start, k -> new ArrayList<>()).add(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        int startNode = pairs[0][0]; 
        for (int node : graph.keySet()) {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        List<int[]> result = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int current = stack.peek();
            List<Integer> neighbors = graph.getOrDefault(current, new ArrayList<>());
            if (!neighbors.isEmpty()) {
                int next = neighbors.remove(neighbors.size() - 1);
                stack.push(next);
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    result.add(new int[] { stack.peek(), current });
                }
            }
        }
        Collections.reverse(result);
        return result.toArray(new int[0][]);
    }
}