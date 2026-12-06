package example.mentor;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
class OrderService {
    private final Map<Long, Order> orders = new LinkedHashMap<>();
    private final Map<Long, Integer> stock = new LinkedHashMap<>(Map.of(1L, 50, 2L, 25));
    private long nextId = 1;

    synchronized Order create(long sku, int quantity) {
        int available = stock.getOrDefault(sku, 0);
        if (quantity <= 0 || quantity > available) {
            throw new IllegalArgumentException("Quantity must be positive and within available stock");
        }
        Order order = new Order(nextId++, sku, quantity, Order.Status.OPEN, Instant.now());
        stock.put(sku, available - quantity);
        orders.put(order.id(), order);
        return order;
    }

    synchronized Optional<Order> cancel(long id) {
        Order order = orders.get(id);
        if (order == null || order.status() == Order.Status.CANCELLED) {
            return Optional.ofNullable(order);
        }
        Order cancelled = new Order(order.id(), order.sku(), order.quantity(),
                Order.Status.CANCELLED, order.createdAt());
        stock.merge(order.sku(), order.quantity(), Integer::sum);
        orders.put(id, cancelled);
        return Optional.of(cancelled);
    }

    synchronized List<Order> list(Order.Status status, Long sku, Instant since) {
        return orders.values().stream()
                .filter(order -> status == null || order.status() == status)
                .filter(order -> sku == null || order.sku() == sku)
                .filter(order -> since == null || !order.createdAt().isBefore(since))
                .toList();
    }
}
