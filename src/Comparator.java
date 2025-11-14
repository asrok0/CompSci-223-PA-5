import java.util.Comparator;

class StringComparator implements Comparator<String> {

    @Override
    public int compare(String arg1, String arg2) {
        return arg1.compareTo(arg2);
    }
}

class StudentComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        if (o1.grade == o2.grade)
            return o1.name.compareTo(o2.name);
        return o1.grade - o2.grade;
    }
}

class EdgeComparator implements Comparator<Edge> {
    @Override
    public int compare(Edge o1, Edge o2) {
        if (o1.weight == o2.weight) {
            if (o1.src == o2.src)
                return o1.dest - o2.dest;
            else
                return o1.src - o2.src;
        }
        return o1.weight - o2.weight;
    }
}