public final class JvmExecutionExample {
    static final class Lazy {
        static final String VALUE = initialize();
        static String initialize() {
            System.out.println("initializing Lazy");
            return "ready";
        }
    }

    public static void main(String[] args) throws Exception {
        Class.forName(Lazy.class.getName(), false, Lazy.class.getClassLoader());
        System.out.println("loaded without initialization");
        System.out.println("value=" + Lazy.VALUE);
    }
}
