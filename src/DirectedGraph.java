public class DirectedGraph {
    public final int n;
    public int m;
    public final Course[] courses;
    public final int[][] adj;
    public final int[] outdegree;


    public DirectedGraph(Course[] courses) {
        this.courses = courses;
        n = courses.length;
        m = 0;

        adj = new int[n][];
        outdegree = new int[n];

        for (int u = 0; u < n; u++) {
            adj[u] = new int[0];
        }
    }


    public boolean addEdge(int u, int v) {

        if (u < 0 || u >= n || v < 0 || v >= n) {
            return false;
        }


        for (int i = 0; i < outdegree[u]; i++) {
            if (adj[u][i] == v) {
                return false;
            }
        }


        if (outdegree[u] == adj[u].length) {
            int newSize = 1;

            if (adj[u].length > 0) {
                newSize = adj[u].length * 2;
            }

            int[] newAdj = new int[newSize];

            for (int i = 0; i < outdegree[u]; i++) {
                newAdj[i] = adj[u][i];
            }

            adj[u] = newAdj;
        }


        adj[u][outdegree[u]] = v;
        outdegree[u]++;
        m++;

        return true;
    }


    public int[] calculateIndegree() {
        int[] indegree = new int[n];

        for (int u = 0; u < n; u++) {
            for (int i = 0; i < outdegree[u]; i++) {
                int v = adj[u][i];
                indegree[v]++;
            }
        }

        return indegree;
    }


    public void displayGraph() {
        System.out.println("DANH SACH MON HOC:");

        for (int u = 0; u < n; u++) {
            System.out.println(u + ": " + courses[u].courseId
                    + " - " + courses[u].courseName
                    + " (" + courses[u].credits + " tin chi)");
        }

        System.out.println("QUAN HE TIEN QUYET:");

        if (m == 0) {
            System.out.println("Khong co quan he tien quyet.");
        }

        for (int u = 0; u < n; u++) {
            for (int i = 0; i < outdegree[u]; i++) {
                int v = adj[u][i];

                System.out.println(courses[u].courseId
                        + " -> " + courses[v].courseId);
            }
        }
    }
}