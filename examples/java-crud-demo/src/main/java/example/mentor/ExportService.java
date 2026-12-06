package example.mentor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
class ExportService {
    private final OrderService orders;

    ExportService(OrderService orders) {
        this.orders = orders;
    }

    String export(Order.Status status, Long sku) {
        List<Order> matchingOrders = orders.list(status, sku, null);
        StringBuilder result = new StringBuilder("id,sku,quantity,status\n");
        for (Order order : matchingOrders) {
            result.append(order.id()).append(',')
                    .append(order.sku()).append(',')
                    .append(order.quantity()).append(',')
                    .append(order.status()).append('\n');
        }
        return result.toString();
    }
}
