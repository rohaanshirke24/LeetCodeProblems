class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);
            dsu.union(a, b);
        }
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        char[] arr = s.toCharArray();
        for (List<Integer> group : groups.values()) {
            List<Character> chars = new ArrayList<>();
            for (int idx : group) {
                chars.add(arr[idx]);
            }
            Collections.sort(group); 
            Collections.sort(chars); 
            for (int i = 0; i < group.size(); i++) {
                arr[group.get(i)] = chars.get(i);
            }
        }
        return new String(arr);
    }
    class DSU {
        int[] parent; 
        int[] rank; 
        DSU(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); 
            }
            return parent[x];
        }
        void union(int x, int y) {
            int xRoot = find(x);
            int yRoot = find(y);
            if (xRoot == yRoot) return;
            if (rank[xRoot] < rank[yRoot]) {
                parent[xRoot] = yRoot; 
            } else if (rank[yRoot] < rank[xRoot]) {
                parent[yRoot] = xRoot; 
            } else {
                parent[yRoot] = xRoot;
                rank[xRoot]++;
            }
        }
    }
}