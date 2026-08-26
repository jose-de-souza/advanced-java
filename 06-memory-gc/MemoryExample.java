import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public final class MemoryExample {
    public static void main(String[] args) {
        Object value = new byte[1_024];
        var weak = new WeakReference<>(value);
        List<Object> retained = new ArrayList<>();
        retained.add(value);
        value = null;
        System.out.println("reachable-through-list=" + (weak.get() != null));
        retained.clear();
        System.out.println("eligible-not-guaranteed-collected=" + (weak.get() != null));
    }
}
