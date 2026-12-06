package example.mentor;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
class StatisticsJob {
    private static final Logger LOG = LoggerFactory.getLogger(StatisticsJob.class);
    private final OrderService orders;

    StatisticsJob(OrderService orders) {
        this.orders = orders;
    }

    @Scheduled(cron = "0 5 0 * * *", zone = "UTC")
    void logPreviousDay() {
        LocalDate today = LocalDate.now(ZoneOffset.UTC);
        Instant start = today.minusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant end = today.atStartOfDay().toInstant(ZoneOffset.UTC);
        List<Order> previousDay = orders.list(null, null, start).stream()
                .filter(order -> order.createdAt().isBefore(end))
                .toList();
        long cancelled = previousDay.stream().filter(order -> order.status() == Order.Status.CANCELLED).count();
        LOG.info("order summary date={} total={} cancelled={}", today.minusDays(1), previousDay.size(), cancelled);
    }
}
