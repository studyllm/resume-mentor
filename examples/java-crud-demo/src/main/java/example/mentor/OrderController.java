package example.mentor;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
class OrderController {
    private final OrderService orders;
    private final ExportService exports;

    OrderController(OrderService orders, ExportService exports) {
        this.orders = orders;
        this.exports = exports;
    }

    @GetMapping
    List<Order> list(@RequestParam(required = false) Order.Status status,
                     @RequestParam(required = false) Long sku,
                     @RequestParam(required = false) Instant since) {
        return orders.list(status, sku, since);
    }

    @PostMapping
    ResponseEntity<Order> create(@RequestBody CreateOrder request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orders.create(request.sku(), request.quantity()));
    }

    @PostMapping("/{id}/cancel")
    ResponseEntity<Order> cancel(@PathVariable long id) {
        return ResponseEntity.of(orders.cancel(id));
    }

    @GetMapping(value = "/export", produces = "text/csv")
    String export(@RequestParam(required = false) Order.Status status, @RequestParam(required = false) Long sku) {
        return exports.export(status, sku);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<String> invalidOrder(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    record CreateOrder(long sku, int quantity) {}
}
