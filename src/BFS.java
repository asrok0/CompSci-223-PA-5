import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS extends Graph {

    public BFS(String filePath) throws FileNotFoundException {
        readUnweightedGraph(filePath);
    }   //End Constructor

    @Override
    public void readUnweightedGraph(String filePath) throws FileNotFoundException {
        super.readUnweightedGraph(filePath);
    }   //End readUnweightedGraph()

    public ArrayList<Integer> execute(int s) {

        ArrayList<Integer> level = new ArrayList<>();
        for (int i = 0; i < adjList.size(); i++) {
            level.add(Integer.MAX_VALUE);
        }

        Queue<Integer> queue = new LinkedList<>();
        level.set(s, 0);
        queue.add(s);

        while (!queue.isEmpty()) {
            int currentVertex = queue.poll();
            int currentLevel = level.get(currentVertex);

            for (Edge edge : adjList.get(currentVertex)) {
                int neighbor = edge.dest;

                if (level.get(neighbor) == Integer.MAX_VALUE) {
                    level.set(neighbor, currentLevel + 1);
                    queue.add(neighbor);
                }
            }
        }

        return level;
    }   //End execute()
}
