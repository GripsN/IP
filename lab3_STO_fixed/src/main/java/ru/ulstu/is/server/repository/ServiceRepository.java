package ru.ulstu.is.server.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.ulstu.is.server.entity.ServiceEntity;
public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
}
