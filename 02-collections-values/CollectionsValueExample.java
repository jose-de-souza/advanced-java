import java.util.HashMap;
import java.util.TreeSet;

public final class CollectionsValueExample {
    record CustomerId(String value) implements Comparable<CustomerId> {
        @Override public int compareTo(CustomerId other) { return value.compareTo(other.value); }
    }

    public static void main(String[] args) {
        var visits = new HashMap<CustomerId, Integer>();
        visits.merge(new CustomerId("C-2"), 1, Integer::sum);
        visits.merge(new CustomerId("C-2"), 1, Integer::sum);
        var ordered = new TreeSet<>(visits.keySet());
        System.out.println("visits=" + visits.get(new CustomerId("C-2")));
        System.out.println("ordered=" + ordered);
    }
}
