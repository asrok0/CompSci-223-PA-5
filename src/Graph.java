import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Graph {

    public ArrayList<ArrayList<Edge>> adjList;

    public void readUnweightedGraph(String filePath) throws FileNotFoundException {
        Scanner fileReader = new Scanner(new FileInputStream(filePath));
        int numVertices = fileReader.nextInt();
        adjList = new ArrayList<>(numVertices);
        for (int i = 0; i < numVertices; i++) {
            int numEdges = fileReader.nextInt();
            ArrayList<Edge> outEdges = new ArrayList<Edge>();
            for (int j = 0; j < numEdges; j++) {
                Edge edge = new Edge(i, fileReader.nextInt(), 1);
                outEdges.add(edge);
            }
            adjList.add(outEdges);
        }
        fileReader.close();
    }

    public void readWeightedGraph(String filePath) throws FileNotFoundException {
        Scanner fileReader = new Scanner(new FileInputStream(filePath));
        int numVertices = fileReader.nextInt();
        adjList = new ArrayList<>(numVertices);
        for (int i = 0; i < numVertices; i++)
            adjList.add(new ArrayList<>());
        while (fileReader.hasNext()) {
            int src = fileReader.nextInt();
            int dest = fileReader.nextInt();
            int weight = fileReader.nextInt();
            Edge edge = new Edge(src, dest, weight);
            adjList.get(src).add(edge);
        }
        fileReader.close();
    }
}