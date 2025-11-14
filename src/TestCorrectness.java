import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeSet;

public class TestCorrectness {

    static final String DIRECTED_GRAPH1_PATH = "directed1.txt";
    static final String DIRECTED_GRAPH2_PATH = "directed2.txt";
    static final String UNDIRECTED_GRAPH1_PATH = "undirected1.txt";
    static final String UNDIRECTED_GRAPH2_PATH = "undirected2.txt";
    static final String DIJKSTRA1 = "dijkstra1.txt";
    static final String DIJKSTRA2 = "dijkstra2.txt";

    public static void testHeapSort() throws Exception {
        System.out.println("*** Test Heap Sort ***\n");
        String[] array = { "abc", "def", "abcd", "bce", "abx", "acfe", "bfr", "xyz", "de", "tyu", "ab", "abcd", "xy",
                "zxy", "abx", "def" };
        System.out.println("Before Sorting:  " + Arrays.toString(array));
        StringHeap.heapSort(array, array.length);
        System.out.println("After Sorting:   " + Arrays.toString(array));
    }


    private static void testDijkstra() throws Exception {
        String filePaths[] = { DIJKSTRA1, DIJKSTRA2 };
        for (int j = 0; j < filePaths.length; j++) {
            System.out.println("\n*** Test Dijkstra " + (j + 1) + " ***");
            Dijkstra dijk = new Dijkstra(filePaths[j]);
            for (int i = 0; i < dijk.adjList.size(); i++) {
                dijk.execute(i);
                System.out.println("\nDistance array (from v" + i + "): "
                        + Arrays.toString(dijk.distance).replaceAll("" + Integer.MAX_VALUE, "infty"));
                System.out.println("Parent array (from v" + i + "):   "
                        + Arrays.toString(dijk.parent).replaceAll("" + Integer.MAX_VALUE, "infty"));
            }
        }
    }

    private static void studentsHeapSort() {
        System.out.println("\n*** Student Heap Sort ***\n");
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

        System.out.println("Original Order: " + students);
        GenericHeapSort.sort(students);
        System.out.print("After Sorting:  " + students);
    }

    static void stringHeapSort() {
        System.out.println("\n*** String Heap Sort ***\n");
        String arr[] = { "abc", "def", "abcd", "bce", "abx", "acfe", "bfr", "xyz", "de", "tyu", "ab", "abcd", "xy",
                "zxy", "abx", "def" };
        System.out.println("Original array: " + Arrays.toString(arr));
        GenericHeapSort.sort(arr, arr.length);
        System.out.println("After sorting:  " + Arrays.toString(arr));
    }

    private static void testTrie() {
        System.out.println("*** Test Trie (Spell Checker) ***\n");
        Trie trie = new Trie();
        String dictionary[] = { "abc$", "abcd$", "bce$", "abx$", "acfe$", "bfr$", "de$" };
        for (int i = 0; i < 7; i++)
            trie.insert(dictionary[i]);

        String document[] = { "abc", "def", "abcd", "bce", "abx", "acfe", "bfr", "xyz", "de", "tyu", "ab" };
        int numWordsInDoc = 11;
        boolean spellCheck[] = new boolean[numWordsInDoc];

        for (int i = 0; i < numWordsInDoc; i++) {
            spellCheck[i] = trie.search(document[i] + "$");
        }

        System.out.println("Dictionary: " + Arrays.toString(dictionary));
        System.out.println("Document:   " + Arrays.toString(document));
        System.out.print("\nIncorrect spellings: ");
        for (int i = 0; i < numWordsInDoc; i++) {
            if (!spellCheck[i])
                System.out.print(document[i] + " ");
        }
    }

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

        System.out.println("\n\n* Set Intersection *");
        System.out.println("\nSet 1: " + arg1);
        System.out.println("Set 2: " + arg2);
        System.out.println("");

        TreeSet<String> answer = Trie.intersection(arg1, arg2);
        System.out.println("Intersection is: " + answer);
    }

    private static void testDFS() throws Exception {
        String filePaths[] = {DIRECTED_GRAPH1_PATH, DIRECTED_GRAPH2_PATH, UNDIRECTED_GRAPH1_PATH, UNDIRECTED_GRAPH2_PATH};
        for (int i = 0; i < filePaths.length; i++) {
            if (i < 2)
                System.out.printf("*** Test DFS on Directed Graph %d ***\n\n", i + 1);
            else System.out.printf("*** Test DFS on Undirected Graph %d ***\n\n", i - 1);
            DFS dfs = new DFS(filePaths[i]);
            for (int j = 0; j < dfs.adjList.size(); j++) {
                ArrayList<Integer> level = dfs.execute(j);
                System.out.println("Level array (from v" + j + "):   "
                        + level.toString().replaceAll("" + Integer.MAX_VALUE, "infty"));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        testTrie();
        testIntersection();
        System.out.println();
        testDFS();
        testHeapSort();
        stringHeapSort();
        studentsHeapSort();
        System.out.println();
        testDijkstra();
    }
}