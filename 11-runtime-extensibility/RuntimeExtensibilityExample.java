import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public final class RuntimeExtensibilityExample {
    public String greet(String name) { return "hello " + name; }

    public static void main(String[] args) throws Throwable {
        var lookup = MethodHandles.lookup();
        var handle = lookup.findVirtual(RuntimeExtensibilityExample.class, "greet",
                MethodType.methodType(String.class, String.class));
        System.out.println((String) handle.invokeExact(new RuntimeExtensibilityExample(), "Java"));
    }
}
