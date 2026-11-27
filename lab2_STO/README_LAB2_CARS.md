# Лабораторная работа №2 — СТО «АВТОЛАЙН»

Основа: предоставленная лабораторная работа №2 «REST API (Многослойная архитектура)» и проект первой лабораторной.

## Реализация пунктов задания
1. `entity/`: `BaseEntity`, `ServiceEntity`, `CarEntity`, `BookingEntity`. Запись ссылается на автомобиль и услугу объектными полями.
2. `repository/`: `CommonRepository`, `MapRepository`, три `@Repository`.
3. `service/`: три `@Service`, CRUD, связи и проверка существования.
4. `api/`: три `@RestController` с `@Valid`.
5. `dto/`: отдельные Rq/Rs для каждой сущности; `Rs.from(entity)` и заполнение entity из Rq.
6. `src/test/`: три отдельных тестовых класса CRUD.
7. Конструкторное внедрение зависимостей Spring IoC.
8. `front/`: React UI для услуг, автомобилей и записей.

## Запуск (Windows)
Требуется Java 21 или 25, Node.js.

Терминал 1 (корень проекта): ` .\gradlew.bat bootRun `
Терминал 2: ` cd front `, затем ` npm install ` и ` npm run start `

Swagger: http://localhost:8080/swagger-ui/index.html
Frontend: http://localhost:5173

API: `/api/1.0/services`, `/api/1.0/cars`, `/api/1.0/bookings`.

## Проверка
В корне: ` .\gradlew.bat test `

Важно: репозитории используют Map в оперативной памяти, после перезапуска тестовые данные создаются заново. Нельзя удалить автомобиль или услугу, пока они используются в записях (HTTP 409).
