import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class TestCorrectness {

    static final String DIRECTED_GRAPH1_PATH = "directed1.txt";
    static final String DIRECTED_GRAPH2_PATH = "directed2.txt";
    static final String UNDIRECTED_GRAPH1_PATH = "undirected1.txt";
    static final String UNDIRECTED_GRAPH2_PATH = "undirected2.txt";
    static final String TOPO1_PATH = "topo1.txt";
    static final String TOPO2_PATH = "topo2.txt";
    static final String TOPO3_PATH = "topo3.txt";
    static final String MST_GRAPH_PATH = "mst_graph.txt";

    public static void testIntersection() {
        ArrayList<String> arg1 = new ArrayList<>();
        arg1.add("xyz");
        arg1.add("abc");
        arg1.add("def");
        arg1.add("efg");
        arg1.add("ghi");
        arg1.add("xyz");
        arg1.add("abc");
        arg1.add("abc");
        arg1.add("ghixx");

        ArrayList<String> arg2 = new ArrayList<>();
        arg2.add("ghi");
        arg2.add("abc");
        arg2.add("def");
        arg2.add("ghix");
        arg2.add("eff");
        arg2.add("xyz");
        arg2.add("xyw");
        arg2.add("abcxyz");

        System.out.println("\n* Set Intersection *");
        System.out.println("\nSet 1: " + arg1);
        System.out.println("Set 2: " + arg2);
        System.out.println("");

        ArrayList<String> answer = SetsAndMaps.intersection(arg1, arg2);
        Collections.sort(answer);
        System.out.println("Intersection is: " + answer);
    }

    public static void testSetAndMap() {
        System.out.println("*** Using Set & Map ***\n");
        char[] str = { 'a', 'b', 'r', 'a', 'c', 'a', 'd', 'a', 'b', 'r', 'a', '$' };
        System.out.print("Sorted order of " + Arrays.toString(str) + " is ");
        SetsAndMaps.bstSort(str, str.length);
        System.out.println(Arrays.toString(str));
        testIntersection();
    }

    private static void testBFS() throws Exception {
        String filePaths[] = {DIRECTED_GRAPH1_PATH, DIRECTED_GRAPH2_PATH, UNDIRECTED_GRAPH1_PATH, UNDIRECTED_GRAPH2_PATH};
        for (int i = 0; i < filePaths.length; i++) {
            if (i < 2)
                System.out.printf("*** Test BFS on Directed Graph %d ***\n\n", i + 1);
            else System.out.printf("*** Test BFS on Undirected Graph %d ***\n\n", i - 1);
            BFS bfs = new BFS(filePaths[i]);
            for (int j = 0; j < bfs.adjList.size(); j++) {
                ArrayList<Integer> level = bfs.execute(j);
                System.out.println("Level array (from v" + j + "):   "
                        + level.toString().replaceAll("" + Integer.MAX_VALUE, "infty"));
            }
            System.out.println();
        }
    }

    private static void testTopologicalSorting() throws Exception {
        String filePaths[] = {TOPO1_PATH, TOPO2_PATH, TOPO3_PATH};
        for (int i = 0; i < filePaths.length; i++) {
            System.out.printf("*** Test Topo %d ***\n\n", i + 1);
            TopologicalSorting mutant = new TopologicalSorting(filePaths[i]);
            ArrayList<Integer> topoOrder = mutant.execute();
            System.out.println("Topological order: " + topoOrder);
            System.out.println();
        }
    }

    private static void testUnionFind() {
        UnionFind uf = new UnionFind(16);
        System.out.println("Initial sets are 0-15\n");
        for (int i = 0; i < 15; i += 4) {
            System.out.printf("UNION(%d,%d)%n", i, i + 1);
            uf.doUnion(i, i + 1);
        }
        System.out.println();
        for (int i = 0; i < 16; i++) {
            System.out.printf("List containing %2d: %s%n", i, uf.find(i));
        }
        System.out.println("\nUNION(0,5)");
        System.out.println("UNION(10,12)");
        System.out.println("UNION(0,10)\n");
        uf.doUnion(0, 5);
        uf.doUnion(10, 12);
        uf.doUnion(0, 10);
        for (int i = 0; i < 16; i++) {
            System.out.printf("List containing %2d: %s%n", i, uf.find(i));
        }
        System.out.println("\nUNION(6,8)");
        System.out.println("UNION(8,5)\n");
        uf.doUnion(6, 8);
        uf.doUnion(8, 5);
        for (int i = 0; i < 16; i++) {
            System.out.printf("List containing %2d: %s%n", i, uf.find(i));
        }
    }

    private static void testKruskal() throws FileNotFoundException {
        Kruskal kruskal = new Kruskal(MST_GRAPH_PATH);
        ArrayList<Edge> mst = kruskal.execute();
        mst.sort(new EdgeComparator());
        int mstWeight = 0;
        for (Edge e : mst)
            mstWeight += e.weight;
        System.out.printf("MST has weight %d%nThe edges are: %s", mstWeight, mst);
    }

    public static void stringSort() {
        System.out.println("*** String Selection Sort ***\n");
        String arr[] = { "abc", "def", "abcd", "bce", "abx", "acfe", "bfr", "xyz", "de", "tyu", "ab", "abcd", "xy",
                "zxy", "abx", "def" };
        ArrayList<String> strings = new ArrayList<String>();
        for (String str : arr)
            strings.add(str);
        GenericSelectionSort<String> stringSelectionSort = new GenericSelectionSort<>(new StringComparator());

        System.out.print("Original Order: " + strings);
        stringSelectionSort.sort(strings);
        System.out.print("\nAfter Sorting:  " + strings);
        System.out.println("\n");
    }

    public static void studentSort() {
        System.out.println("*** Student Selection Sort ***\n");

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("B", 88));
        students.add(new Student("I", 77));
        students.add(new Student("K", 77));
        students.add(new Student("D", 87));
        students.add(new Student("E", 83));
        students.add(new Student("J", 88));
        students.add(new Student("F", 78));
        students.add(new Student("G", 93));
        students.add(new Student("H", 91));
        students.add(new Student("C", 77));
        students.add(new Student("A", 78));

        System.out.print("Original Order: " + students);

        // Create selection sort instance for sorting Students using the StudentComparator
        GenericSelectionSort<Student> studentSelectionSort = new GenericSelectionSort<>(new StudentComparator());

        studentSelectionSort.sort(students);
        System.out.print("\nAfter Sorting:  " + students);
    }

    public static void main(String[] args) throws Exception {

        testSetAndMap();
        System.out.println();
        System.out.println("*** Checking Graph Filepath ***\n");
        UnderstandingAdjacencyList.play(MST_GRAPH_PATH);
        System.out.println();
        testTopologicalSorting();
        testBFS();
        System.out.println("*** Union-Find ***\n");
        testUnionFind();
        System.out.println();
        stringSort();
        studentSort();
        System.out.println();
        System.out.println("\n*** Kruskal ***\n");
        testKruskal();
    }
}