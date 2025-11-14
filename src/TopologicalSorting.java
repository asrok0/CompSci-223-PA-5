import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSorting extends Graph {
    public TopologicalSorting(String filePath) throws FileNotFoundException {
        readUnweightedGraph(filePath);
    }

    public ArrayList<Integer> execute() throws Exception {
        ArrayList<Integer> topoOrder = new ArrayList<>();
        int n = adjList.size();
        int[] inDegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (Edge e : adjList.get(i)) {
                inDegree[e.dest]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int processedCount = 0;
        while (!queue.isEmpty()) {
            int node = queue.poll();
            topoOrder.add(node);

            for (Edge e : adjList.get(node)) {
                inDegree[e.dest]--;
                if (inDegree[e.dest] == 0) {
                    queue.offer(e.dest);
                }
            }
            processedCount++;
        }

        if (processedCount != n) {
            return new ArrayList<>();
        }

        return topoOrder;
    }
}