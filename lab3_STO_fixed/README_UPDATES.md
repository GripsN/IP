# Лабораторная №3 — СТО АВТОЛАЙН (на основе последней ЛР №2)

Добавлено к JPA/H2 версии ЛР №3:
- тип кузова BodyType (enum) в CarEntity, CarRq, CarRs, CarService и на сайте React;
- пользователи UserEntity, UserRole (CLIENT, EMPLOYEE, ADMIN), JpaRepository, CRUD, DTO и раздел «Пользователи» на сайте;
- хранение пользователей в H2 (таблица APP_USERS), транзакции и тест пользователей;
- сохранены отчёты, проекции, связи Booking-Car-Service и тесты ЛР №3.

Роли — подготовка к следующим работам, **авторизации и выдачи прав ещё нет**. Пароли не хранятся.

Запуск: `./gradlew.bat clean test`, затем `./gradlew.bat bootRun`. Сайт: `cd front`, `npm install`, `npm run dev`.
Swagger: http://localhost:8080/swagger-ui/index.html
H2 Console: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:file:./data/avtoline;DB_CLOSE_ON_EXIT=FALSE, user: sa, пароль пустой.
