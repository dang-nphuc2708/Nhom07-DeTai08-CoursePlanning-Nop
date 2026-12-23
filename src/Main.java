import java.util.Scanner;

public class Main {


    public static DirectedGraph readGraph(Scanner sc) {
        if (!sc.hasNextInt()) {
            System.out.println("Loi: Khong doc duoc so luong mon hoc (n).");
            return null;
        }
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Loi: So luong mon hoc phai lon hon 0.");
            return null;
        }

        Course[] courses = new Course[n];
        for (int i = 0; i < n; i++) {
            if (!sc.hasNext()) {
                System.out.println("Loi: Thieu ma mon hoc o dong mon thu " + (i + 1) + ".");
                return null;
            }
            String courseId = sc.next();


            for (int j = 0; j < i; j++) {
                if (courses[j].courseId.equals(courseId)) {
                    System.out.println("Loi: Trung ma mon hoc (" + courseId + ").");
                    return null;
                }
            }

            if (!sc.hasNextInt()) {
                System.out.println("Loi: So tin chi khong hop le cho mon " + courseId + ".");
                return null;
            }
            int credits = sc.nextInt();
            if (credits <= 0) {
                System.out.println("Loi: So tin chi phai la so nguyen duong (" + courseId + ").");
                return null;
            }

            String courseName = "";
            if (sc.hasNextLine()) {
                courseName = sc.nextLine().trim();
            }
            if (courseName.isEmpty()) {
                System.out.println("Loi: Ten mon hoc khong duoc rong (" + courseId + ").");
                return null;
            }

            try {
                courses[i] = new Course(courseId, courseName, credits);
            } catch (IllegalArgumentException e) {
                System.out.println("Loi tao mon hoc: " + e.getMessage());
                return null;
            }
        }

        if (!sc.hasNextInt()) {
            System.out.println("Loi: Khong doc duoc so quan he tien quyet (m).");
            return null;
        }
        int m = sc.nextInt();
        if (m < 0) {
            System.out.println("Loi: So quan he tien quyet khong duoc am.");
            return null;
        }

        DirectedGraph graph = new DirectedGraph(courses);
        for (int i = 0; i < m; i++) {
            if (!sc.hasNextInt()) {
                System.out.println("Loi: Thieu dinh nguon u o canh thu " + (i + 1) + ".");
                return null;
            }
            int u = sc.nextInt();
            if (!sc.hasNextInt()) {
                System.out.println("Loi: Thieu dinh dich v o canh thu " + (i + 1) + ".");
                return null;
            }
            int v = sc.nextInt();

            if (!graph.addEdge(u, v)) {
                System.out.println("Loi: Canh khong hop le hoac bi trung (" + u + " -> " + v + ").");
                return null;
            }
        }

        return graph;
    }


    public static void displayTopoOrder(DirectedGraph graph, int[] topoOrder) {
        if (topoOrder == null || topoOrder.length < graph.n) {
            System.out.println("Khong the hien thi thu tu to-po hop le (do thi co chu trinh).");
            return;
        }

        System.out.print("THU TU TO-PO: ");
        for (int i = 0; i < topoOrder.length; i++) {
            int u = topoOrder[i];
            System.out.print(graph.courses[u].courseId);
            if (i < topoOrder.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DirectedGraph graph = readGraph(sc);
        if (graph == null) {
            System.out.println("Dung chuong trinh do du lieu dau vao khong hop le.");
            sc.close();
            return;
        }

        if (!sc.hasNextInt()) {
            System.out.println("Loi: Khong doc duoc gioi han tin chi (maxCredits).");
            sc.close();
            return;
        }
        int maxCredits = sc.nextInt();
        sc.close();

        graph.displayGraph();
        System.out.println();

        int[] topoOrder = TopologicalSort.kahn(graph);
        if (topoOrder.length < graph.n) {
            System.out.println("PHAT HIEN CHU TRINH TIEN QUYET! Khong the sap xep to-po va chia hoc ky.");
            return;
        }

        displayTopoOrder(graph, topoOrder);
        System.out.println();

        if (maxCredits <= 0) {
            System.out.println("Loi: Gioi han tin chi moi hoc ky phai la so nguyen duong.");
            return;
        }

        int[] semester = SemesterPlanner.planSemesters(graph, maxCredits);
        SemesterPlanner.displayPlan(graph, semester, maxCredits);
    }
}