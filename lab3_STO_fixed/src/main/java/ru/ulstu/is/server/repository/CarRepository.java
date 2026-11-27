package ru.ulstu.is.server.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.ulstu.is.server.entity.CarEntity;
public interface CarRepository extends JpaRepository<CarEntity, Long> {
}
