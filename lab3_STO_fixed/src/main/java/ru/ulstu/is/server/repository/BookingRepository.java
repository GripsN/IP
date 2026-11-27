//Это JPQL-запрос, который группирует записи по услугам, подсчитывает количество записей 
// и суммарную стоимость услуг
package ru.ulstu.is.server.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.ulstu.is.server.entity.BookingEntity;
public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    boolean existsByCarId(Long carId);
    boolean existsByServiceId(Long serviceId);
    @Query("""
        SELECT s.name AS serviceName, COUNT(b) AS bookingCount,
               COALESCE(SUM(s.price), 0) AS totalRevenue
        FROM BookingEntity b JOIN b.service s
        WHERE (:status IS NULL OR b.status = :status)
        GROUP BY s.id, s.name
        ORDER BY COUNT(b) DESC
        """)
    List<BookingStatisticsProjection> statisticsByService(@Param("status") String status);
    @Query("""
        SELECT c.brand AS brand, COUNT(b) AS bookingCount
        FROM BookingEntity b JOIN b.car c
        WHERE (:status IS NULL OR b.status = :status)
        GROUP BY c.brand
        ORDER BY COUNT(b) DESC
        """)
    List<CarStatisticsProjection> statisticsByBrand(@Param("status") String status);
}
