package ru.ulstu.is.server.repository;

import org.springframework.stereotype.Repository;
import ru.ulstu.is.server.entity.CarEntity;

@Repository

public class CarRepository extends MapRepository<CarEntity> implements CommonRepository<CarEntity> {
}
