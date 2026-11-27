package ru.ulstu.is.server.service;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ulstu.is.server.repository.*;
@Service
@Transactional(readOnly = true)
public class ReportService {
    private final BookingRepository bookings;
    public ReportService(BookingRepository bookings) { this.bookings = bookings; }
    public List<BookingStatisticsProjection> byService(String status) {
        return bookings.statisticsByService(status == null || status.isBlank() ? null : status);
    }
    public List<CarStatisticsProjection> byBrand(String status) {
        return bookings.statisticsByBrand(status == null || status.isBlank() ? null : status);
    }
}
