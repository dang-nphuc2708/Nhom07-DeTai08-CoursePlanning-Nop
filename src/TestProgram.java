public class TestProgram {

    public static DirectedGraph sampleGraph() {
        Course[] courses = new Course[4];
        courses[0] = new Course("A", "Introduction to Programming", 3);
        courses[1] = new Course("B", "Discrete Mathematics", 3);
        courses[2] = new Course("C", "Data Structures", 3);
        courses[3] = new Course("D", "Algorithms", 3);

        DirectedGraph graph = new DirectedGraph(courses);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        return graph;
    }


    private static boolean isValidTopo(DirectedGraph graph, int[] topoOrder) {
        if (topoOrder == null || topoOrder.length != graph.n) {
            return false;
        }
        int[] pos = new int[graph.n];
        boolean[] seen = new boolean[graph.n];

        for (int i = 0; i < topoOrder.length; i++) {
            int u = topoOrder[i];
            if (u < 0 || u >= graph.n || seen[u]) {
                return false;
            }
            seen[u] = true;
            pos[u] = i;
        }

        for (int u = 0; u < graph.n; u++) {
            for (int i = 0; i < graph.outdegree[u]; i++) {
                int v = graph.adj[u][i];
                if (pos[u] >= pos[v]) {
                    return false;
                }
            }
        }
        return true;
    }


    private static boolean isValidPlan(DirectedGraph graph, int[] semester, int maxCredits) {
        if (semester == null || semester.length != graph.n || maxCredits <= 0) {
            return false;
        }

        int maxSem = 0;
        for (int u = 0; u < graph.n; u++) {
            if (semester[u] < 1) {
                return false;
            }
            if (semester[u] > maxSem) {
                maxSem = semester[u];
            }
        }


        int[] semCredits = new int[maxSem + 1];
        for (int u = 0; u < graph.n; u++) {
            semCredits[semester[u]] += graph.courses[u].credits;
        }
        for (int s = 1; s <= maxSem; s++) {
            if (semCredits[s] > maxCredits) {
                return false;
            }
        }


        for (int u = 0; u < graph.n; u++) {
            for (int i = 0; i < graph.outdegree[u]; i++) {
                int v = graph.adj[u][i];
                if (semester[u] >= semester[v]) {
                    return false;
                }
            }
        }
        return true;
    }


    private static DirectedGraph buildLargeDAG(int n, int edgesPerNode) {
        Course[] courses = new Course[n];
        for (int i = 0; i < n; i++) {
            int credits = (i % 3) + 2;
            courses[i] = new Course("C" + i, "Course " + i, credits);
        }
        DirectedGraph graph = new DirectedGraph(courses);
        for (int u = 0; u < n; u++) {
            for (int step = 1; step <= edgesPerNode; step++) {
                int v = u + step;
                if (v < n) {
                    graph.addEdge(u, v);
                }
            }
        }
        return graph;
    }

    private static void printResult(String testName, boolean passed) {
        System.out.println((passed ? "[PASS] " : "[FAIL] ") + testName);
    }


    public static void runTests() {
        System.out.println("=== BAT DAU KIEM THU ===");


        DirectedGraph g1 = sampleGraph();
        int[] topo1 = TopologicalSort.kahn(g1);
        int[] sem1 = SemesterPlanner.planSemesters(g1, 6);
        boolean t1 = !TopologicalSort.hasCycle(g1)
                && isValidTopo(g1, topo1)
                && topo1[0] == 0 && topo1[1] == 1 && topo1[2] == 2 && topo1[3] == 3
                && isValidPlan(g1, sem1, 6)
                && sem1[0] == 1 && sem1[1] == 1 && sem1[2] == 2 && sem1[3] == 3;
        printResult("1. Du lieu mau hop le (cap=6: A,B ky 1; C ky 2; D ky 3)", t1);


        DirectedGraph g2 = sampleGraph();
        g2.addEdge(3, 0);
        boolean t2 = TopologicalSort.hasCycle(g2)
                && TopologicalSort.kahn(g2).length < g2.n
                && SemesterPlanner.planSemesters(g2, 6) == null;
        printResult("2. Do thi co chu trinh (D -> A)", t2);


        DirectedGraph g3 = sampleGraph();
        boolean t3 = SemesterPlanner.planSemesters(g3, 2) == null;
        printResult("3. Gioi han 2 tin chi (mon 3 tin chi -> khong the lap ke hoach)", t3);


        DirectedGraph g4 = sampleGraph();
        int[] sem4 = SemesterPlanner.planSemesters(g4, 3);
        int maxSem4 = 0;
        if (sem4 != null) {
            for (int u = 0; u < g4.n; u++) {
                if (sem4[u] > maxSem4) maxSem4 = sem4[u];
            }
        }
        boolean t4 = isValidPlan(g4, sem4, 3) && maxSem4 == 4;
        printResult("4. Gioi han 3 tin chi (4 ky, moi ky 1 mon)", t4);


        Course[] c5 = {
                new Course("M1", "Mon 1", 3),
                new Course("M2", "Mon 2", 3),
                new Course("M3", "Mon 3", 3)
        };
        DirectedGraph g5 = new DirectedGraph(c5);
        int[] topo5 = TopologicalSort.kahn(g5);
        int[] sem5 = SemesterPlanner.planSemesters(g5, 6);
        boolean t5 = !TopologicalSort.hasCycle(g5) && isValidTopo(g5, topo5) && isValidPlan(g5, sem5, 6);
        printResult("5. Khong co canh tien quyet", t5);


        DirectedGraph g6 = sampleGraph();
        boolean addedSelf = g6.addEdge(0, 0);
        boolean t6 = addedSelf && TopologicalSort.hasCycle(g6) && SemesterPlanner.planSemesters(g6, 6) == null;
        printResult("6. Self-loop (0 -> 0) phat hien chu trinh", t6);


        DirectedGraph g7 = sampleGraph();
        boolean dupEdge = g7.addEdge(0, 2);
        boolean outBound1 = g7.addEdge(-1, 2);
        boolean outBound2 = g7.addEdge(0, 4);
        boolean t7 = !dupEdge && !outBound1 && !outBound2;
        printResult("7. Canh trung va chi so ngoai mien tra ve false", t7);


        DirectedGraph g8 = sampleGraph();
        boolean t8 = SemesterPlanner.planSemesters(g8, 0) == null;
        printResult("8. Gioi han tin chi = 0 tra ve null", t8);


        boolean t9 = false;
        try {
            new Course("X", "Invalid Course", 0);
        } catch (IllegalArgumentException e) {
            t9 = true;
        }
        printResult("9. Mon co tin chi = 0 nem IllegalArgumentException", t9);


        DirectedGraph g10 = buildLargeDAG(100, 3);
        int[] topo10 = TopologicalSort.kahn(g10);
        int[] sem10 = SemesterPlanner.planSemesters(g10, 15);
        boolean t10 = !TopologicalSort.hasCycle(g10) && isValidTopo(g10, topo10) && isValidPlan(g10, sem10, 15);
        printResult("10. Du lieu lon (V=100, E=" + g10.m + ")", t10);
    }


    public static long measureTime(DirectedGraph graph, int maxCredits) {
        long startTime = System.nanoTime();
        TopologicalSort.kahn(graph);
        SemesterPlanner.planSemesters(graph, maxCredits);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static void main(String[] args) {
        runTests();

        System.out.println("\n=== DO THOI GIAN THUC NGHIEM (TRUNG BINH 10 LAN) ===");
        int[] sizes = { 50, 200, 500, 1000 };
        int maxCredits = 15;
        int runs = 10;

        for (int i = 0; i < sizes.length; i++) {
            DirectedGraph g = buildLargeDAG(sizes[i], 3);


            measureTime(g, maxCredits);

            long totalNs = 0;
            for (int r = 0; r < runs; r++) {
                totalNs += measureTime(g, maxCredits);
            }
            long avgNs = totalNs / runs;
            double avgMs = avgNs / 1_000_000.0;

            System.out.printf("V = %4d | E = %4d | maxCredits = %2d | Trung binh: %10d ns (%.4f ms)%n",
                    g.n, g.m, maxCredits, avgNs, avgMs);
        }
    }
}