import java.util.ArrayList;
import java.util.List;

public final class TypeSystemExample {
    public static void main(String[] args) {
        List<Integer> integers = List.of(2, 3, 5);
        List<Number> numbers = new ArrayList<>();

        copy(integers, numbers);

        System.out.println("sum=" + sum(integers));
        System.out.println("copied=" + numbers);
        System.out.println("runtime-type=" + integers.getClass().getName());
    }

    private static double sum(List<? extends Number> values) {
        return values.stream().mapToDouble(Number::doubleValue).sum();
    }

    private static <T> void copy(List<? extends T> source, List<? super T> destination) {
        destination.addAll(source);
    }
}
