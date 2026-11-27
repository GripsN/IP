package ru.ulstu.is.server;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.ulstu.is.server.service.ReportService;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Transactional
class ReportServiceTests {
    @Autowired ReportService reports;
    @Test void byService() { assertNotNull(reports.byService(null)); }
    @Test void byBrand() { assertNotNull(reports.byBrand(null)); }
}
