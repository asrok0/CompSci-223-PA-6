import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class DFS extends Graph {

    public DFS(String filePath) throws FileNotFoundException {
        readUnweightedGraph(filePath);
    }   //End Constructor

    public ArrayList<Integer> execute(int s) {

        int n = adjList.size();
        ArrayList<Integer> level = new ArrayList<>();
        boolean[] closed = new boolean[n];

        for (int i = 0; i < n; i++) {
            level.add(Integer.MAX_VALUE);
        }

        Stack<Integer> vertexStack = new Stack<>();
        vertexStack.push(s);
        level.set(s, 0);

        while (!vertexStack.isEmpty()) {
            int v = vertexStack.pop();
            if (closed[v]) continue;
            closed[v] = true;

            for (Edge e : adjList.get(v)) {
                int w = e.dest;
                if (closed[w]) continue;
                level.set(w, level.get(v) + 1);
                vertexStack.push(w);
            }
        }

        return level;

    }   //End execute()

}   //End Class