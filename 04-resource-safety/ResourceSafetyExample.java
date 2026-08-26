public final class ResourceSafetyExample {
    static final class FailingResource implements AutoCloseable {
        @Override public void close() { throw new IllegalStateException("close"); }
    }

    public static void main(String[] args) {
        try (var ignored = new FailingResource()) {
            throw new IllegalArgumentException("work");
        } catch (Exception failure) {
            System.out.println("primary=" + failure.getMessage());
            System.out.println("suppressed=" + failure.getSuppressed()[0].getMessage());
        }
    }
}
