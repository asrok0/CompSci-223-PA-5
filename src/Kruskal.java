import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class Kruskal extends Graph {

    public Kruskal(String filePath) throws FileNotFoundException {
        readWeightedGraph(filePath);
    }   //End Kruskal()

    public ArrayList<Edge> execute() {

        ArrayList<Edge> allEdges = new ArrayList<>();

        for (ArrayList<Edge> edges : adjList) {
            allEdges.addAll(edges);
        }

        GenericSelectionSort<Edge> sorter = new GenericSelectionSort<>(new EdgeComparator());
        sorter.sort(allEdges);

        ArrayList<Edge> mst = new ArrayList<>();
        UnionFind uf = new UnionFind(adjList.size());

        for (Edge edge : allEdges) {
            ArrayList<Integer> set1 = uf.find(edge.src);
            ArrayList<Integer> set2 = uf.find(edge.dest);

            if (set1 != set2) {
                mst.add(edge);
                uf.doUnion(edge.src, edge.dest);
            }
        }

        return mst;

    }   //End execute()
}   //End Class