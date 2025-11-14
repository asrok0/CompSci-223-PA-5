import java.util.ArrayList;

public class UnionFind {

    private ArrayList<ArrayList<Integer>> representatives;

    public UnionFind(int initialNumSets) {

        representatives = new ArrayList<>();
        for (int i = 0; i < initialNumSets; i++) {
            makeSet(i);
        }

    }   //End Constructor()

    public void makeSet(int x) {

        ArrayList<Integer> set = new ArrayList<>();
        set.add(x);
        representatives.add(set);

    }   //End makeSet()

    public ArrayList<Integer> find(int x) {

        for (ArrayList<Integer> set : representatives) {
            if (set.contains(x)) {return set;}
        }

        return null;

    }   //End find()

    private void append(ArrayList<Integer> arg1, ArrayList<Integer> arg2) {

        arg1.addAll(arg2);

    }   //End append()

    public void doUnion(int x, int y) {

        ArrayList<Integer> set1 = find(x);
        ArrayList<Integer> set2 = find(y);

        if (set1 != set2) {
            append(set1, set2);
            representatives.remove(set2);
        }

    }   //End doUnion()
}   //End Class