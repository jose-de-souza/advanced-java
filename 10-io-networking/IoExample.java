import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public final class IoExample {
    public static void main(String[] args) throws Exception {
        var path = Files.createTempFile("advanced-java", ".txt");
        try {
            try (var channel = FileChannel.open(path, StandardOpenOption.WRITE)) {
                channel.write(StandardCharsets.UTF_8.encode("channel-data"));
            }
            try (var channel = FileChannel.open(path, StandardOpenOption.READ)) {
                var buffer = ByteBuffer.allocate(32);
                channel.read(buffer);
                buffer.flip();
                System.out.println(StandardCharsets.UTF_8.decode(buffer));
            }
        } finally {
            Files.deleteIfExists(path);
        }
    }
}
