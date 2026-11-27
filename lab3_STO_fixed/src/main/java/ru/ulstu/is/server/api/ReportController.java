package ru.ulstu.is.server.api;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import ru.ulstu.is.server.repository.*;
import ru.ulstu.is.server.service.ReportService;
@RestController
@RequestMapping("/api/1.0/reports")
public class ReportController {
    private final ReportService service;
    public ReportController(ReportService service) { this.service = service; }
    @GetMapping("/services")
    public List<BookingStatisticsProjection> byService(@RequestParam(required = false) String status) {
        return service.byService(status);
    }
    @GetMapping("/cars")
    public List<CarStatisticsProjection> byBrand(@RequestParam(required = false) String status) {
        return service.byBrand(status);
    }
}
