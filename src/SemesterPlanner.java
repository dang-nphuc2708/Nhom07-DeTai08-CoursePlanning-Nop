public class SemesterPlanner {


    public static int[] planSemesters(DirectedGraph graph, int maxCredits) {
        if (maxCredits <= 0) {
            return null;
        }

        int n = graph.n;
        for (int u = 0; u < n; u++) {
            int credits = graph.courses[u].credits;
            if (credits <= 0 || credits > maxCredits) {
                return null;
            }
        }

        int[] indegree = graph.calculateIndegree();
        int[] semester = new int[n];
        boolean[] completed = new boolean[n];
        int completedCount = 0;
        int currentSemester = 1;

        while (completedCount < n) {
            int totalCredits = 0;
            int selectedCount = 0;


            for (int u = 0; u < n; u++) {
                int credits = graph.courses[u].credits;
                if (!completed[u] && indegree[u] == 0
                        && credits <= maxCredits - totalCredits) {
                    semester[u] = currentSemester;
                    totalCredits += credits;
                    selectedCount++;
                }
            }

            if (selectedCount == 0) {
                return null;
            }


            for (int u = 0; u < n; u++) {
                if (semester[u] == currentSemester) {
                    completed[u] = true;
                    for (int i = 0; i < graph.outdegree[u]; i++) {
                        int v = graph.adj[u][i];
                        indegree[v]--;
                    }
                }
            }

            completedCount += selectedCount;
            currentSemester++;
        }

        return semester;
    }

    public static void displayPlan(DirectedGraph graph, int[] semester, int maxCredits) {
        if (semester == null) {
            System.out.println("Khong the lap ke hoach hoc ky.");
            return;
        }

        int semesterCount = 0;
        for (int u = 0; u < graph.n; u++) {
            if (semester[u] > semesterCount) {
                semesterCount = semester[u];
            }
        }

        for (int currentSemester = 1; currentSemester <= semesterCount; currentSemester++) {
            System.out.println("Hoc ky " + currentSemester);
            int totalCredits = 0;

            for (int u = 0; u < graph.n; u++) {
                if (semester[u] == currentSemester) {
                    Course course = graph.courses[u];
                    System.out.println("  " + course.courseId + " - " + course.courseName
                            + " (" + course.credits + " tin chi)");
                    totalCredits += course.credits;
                }
            }

            System.out.println("  Tong tin chi: " + totalCredits + "/" + maxCredits);
        }

        System.out.println("Tong so hoc ky: " + semesterCount);
    }
}