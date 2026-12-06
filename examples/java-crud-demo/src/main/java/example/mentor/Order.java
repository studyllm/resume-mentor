package example.mentor;

import java.time.Instant;

public record Order(long id, long sku, int quantity, Status status, Instant createdAt) {
    public enum Status {
        OPEN, CANCELLED
    }
}
