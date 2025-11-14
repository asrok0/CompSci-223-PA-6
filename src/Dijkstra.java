import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.PriorityQueue;

class PriorityQueuePair {

    public int item;
    public int priority;

    public PriorityQueuePair(int item, int priority) {
        this.item = item;
        this.priority = priority;
    }   //End Constructor

}   //End PriorityQueuePair Class

class PriorityQueuePairComparator implements Comparator<PriorityQueuePair> {

    @Override
    public int compare(PriorityQueuePair o1, PriorityQueuePair o2) {
        return o1.priority - o2.priority;
    }   //End compare()

}   //End PriorityQueuePairComparator Class

public class Dijkstra extends Graph {

    public int distance[], parent[];
    private boolean closed[];

    public Dijkstra(String filePath) throws FileNotFoundException {
        readWeightedGraph(filePath);
    }   //End Constructor

    public void execute(int source) {

        int n = adjList.size();

        distance = new int[n];
        parent = new int [n];
        boolean[] closed = new boolean[n];

        for (int i = 0; i < n; i++) {
            distance[i] = Integer.MAX_VALUE;
            parent[i] = -1;
            closed[i] = false;
        }

        distance[source] = 0;

        PriorityQueue<PriorityQueuePair> open = new PriorityQueue<>(new PriorityQueuePairComparator());
        open.add(new PriorityQueuePair(source, 0));

        while (!open.isEmpty()) {
            PriorityQueuePair minElement = open.poll();
            int minVertex = minElement.item;

            if (closed[minVertex]) {continue;}
            closed[minVertex] = true;

            for (Edge adjEdge : adjList.get(minVertex)) {
                int adjVertex = adjEdge.dest;
                int newDist = distance[minVertex] + adjEdge.weight;

                if (!closed[adjVertex] && newDist < distance[adjVertex]) {
                    distance[adjVertex] = newDist;
                    parent[adjVertex] = minVertex;
                    open.add(new PriorityQueuePair(adjVertex, newDist));
                }
            }
        }

    }   //End execute()
}   //End Dijkstra Class