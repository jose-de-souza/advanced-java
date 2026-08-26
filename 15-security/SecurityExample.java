import java.nio.file.Path;

public final class SecurityExample {
    static Path resolveInside(Path root, String userPath) {
        Path normalizedRoot = root.toAbsolutePath().normalize();
        Path candidate = normalizedRoot.resolve(userPath).normalize();
        if (!candidate.startsWith(normalizedRoot)) throw new SecurityException("path traversal");
        return candidate;
    }

    public static void main(String[] args) {
        Path root = Path.of("uploads");
        System.out.println("accepted=" + resolveInside(root, "customer/report.txt").endsWith("report.txt"));
        try {
            resolveInside(root, "../secret.txt");
        } catch (SecurityException expected) {
            System.out.println("rejected=path traversal");
        }
    }
}
