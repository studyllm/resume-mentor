package example.mentor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class OrderServiceTest {
    private final OrderService orders = new OrderService();

    @Test
    void repeatedCancellationReleasesStockOnce() {
        Order order = orders.create(1, 50);
        assertThrows(IllegalArgumentException.class, () -> orders.create(1, 1));
        assertEquals(Order.Status.CANCELLED, orders.cancel(order.id()).orElseThrow().status());
        orders.cancel(order.id());
        orders.create(1, 50);
        assertThrows(IllegalArgumentException.class, () -> orders.create(1, 1));
    }

    @Test
    void exportHonoursStatusAndSkuFilters() {
        Order matching = orders.create(1, 3);
        Order cancelled = orders.create(1, 2);
        orders.cancel(cancelled.id());
        orders.create(2, 4);
        assertEquals("id,sku,quantity,status\n" + matching.id() + ",1,3,OPEN\n",
                new ExportService(orders).export(Order.Status.OPEN, 1L));
    }
}
