public class TopologicalSort {


    public static int[] kahn(DirectedGraph graph) {
        int n = graph.n;
        int[] indegree = graph.calculateIndegree();
        ArrayQueue queue = new ArrayQueue(n);
        int[] order = new int[n];
        int count = 0;


        for (int u = 0; u < n; u++) {
            if (indegree[u] == 0) {
                queue.offer(u);
            }
        }


        while (!queue.isEmpty()) {
            int u = queue.poll();
            order[count] = u;
            count++;

            for (int i = 0; i < graph.outdegree[u]; i++) {
                int v = graph.adj[u][i];
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }


        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = order[i];
        }
        return result;
    }


    public static boolean hasCycle(DirectedGraph graph) {
        return kahn(graph).length < graph.n;
    }
}
