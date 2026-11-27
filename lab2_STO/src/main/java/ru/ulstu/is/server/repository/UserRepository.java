package ru.ulstu.is.server.repository;

import org.springframework.stereotype.Repository;
import ru.ulstu.is.server.entity.UserEntity;

@Repository
public class UserRepository extends MapRepository<UserEntity> implements CommonRepository<UserEntity> {
}
